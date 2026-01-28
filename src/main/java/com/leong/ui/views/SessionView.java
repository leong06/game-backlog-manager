package com.leong.ui.views;


import com.leong.entity.Game;
import com.leong.entity.GamingSession;
import com.leong.service.GameService;
import com.leong.service.GamingSessionService;
import com.leong.ui.views.components.MainLayout;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Route(value = "sessions", layout = MainLayout.class)
@PageTitle("Sessions")
public class SessionView extends VerticalLayout implements BeforeEnterObserver {
    private final GameService gameService;
    private final GamingSessionService sessionService;

    Button startSession;
    Button manualSession;
    Button dialogStartSession;
    Button dialogStopSession;
    Dialog sessionDialog;
    ComboBox<Game> games;
    Span timerLabel;
    LocalDateTime startTime;
    Grid<GamingSession> sessionGrid;


    public SessionView(GameService gameService, GamingSessionService sessionService){
        this.gameService = gameService;
        this.sessionService = sessionService;


        add(new H1("Sessions"));
        setToolbar();
        configureSessionDialog();
        configureGrid();
    }




    private void setToolbar(){
        startSession = new Button("New Session", new Icon(VaadinIcon.PLUS));
        startSession.addClickListener(e -> sessionDialog.open());

        manualSession = new Button("Manual Session", new Icon(VaadinIcon.ADJUST));

        HorizontalLayout toolbar = new HorizontalLayout(startSession);

        add(toolbar);
    }

    private void configureSessionDialog(){
        sessionDialog = new Dialog();
        sessionDialog.setHeaderTitle("Session");
        games = new ComboBox<>("Select Game");
        games.setItems(gameService.findAll()); // TO-DO: Display only currently playing games here
        games.setItemLabelGenerator(Game::getTitle);

        timerLabel = new Span("00:00:00");
        timerLabel.getStyle().set("font-size", "2em").set("font-weight", "bold");
        timerLabel.setVisible(false);

        dialogStartSession = new Button("Start Session");
        dialogStartSession.addClickListener(e -> startSession());

        dialogStopSession = new Button("Stop Session");
        dialogStopSession.setEnabled(false);
        dialogStopSession.addClickListener(e -> stopSession());

        sessionDialog.add(new VerticalLayout(games, timerLabel, dialogStartSession, dialogStopSession));
        this.add(sessionDialog);

        addAttachListener(event -> {
            UI ui = event.getUI();
            ui.setPollInterval(1000);
            ui.addPollListener(pollEvent -> updateTimer());
        });

        addDetachListener(event -> {
           event.getUI().setPollInterval(-1);
        });

    }

    private void configureGrid(){
        sessionGrid = new Grid<>(GamingSession.class, false);

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        sessionGrid.addColumn(session -> session.getGame() != null ? session.getGame().getTitle() : "Unknown").setHeader("Game");
        sessionGrid.addColumn(session -> session.getStartTime().format(dateTimeFormatter)).setHeader("Start Time");
        sessionGrid.addColumn(session -> session.getEndTime().format(dateTimeFormatter)).setHeader("End Time");
        sessionGrid.addColumn(session -> session.getDurationMinutes() + " minutes").setHeader("Duration");

        List<GamingSession> sessions = sessionService.findAll();
        sessionGrid.setItems(sessions);

        this.add(sessionGrid);
    }


    private void updateTimer() {
        if (startTime != null) {
            Duration duration = Duration.between(startTime, LocalDateTime.now());
            long s = duration.getSeconds();
            timerLabel.setText(String.format("%02d:%02d:%02d", s / 3600, (s % 3600) / 60, s % 60));
        }
    }

    private void stopSession() {
        LocalDateTime endTime = LocalDateTime.now();
        GamingSession session = new GamingSession();
        session.setGame(games.getValue());
        session.setStartTime(startTime);
        session.setEndTime(endTime);

        long durationMinutes = Duration.between(startTime, endTime).toMinutes();
        session.setDurationMinutes((int) durationMinutes);

        sessionService.save(session);

        Notification.show("Session stopped!");

        startTime = null;
        timerLabel.setVisible(false);
        timerLabel.setText("00:00:00");
        dialogStartSession.setEnabled(true);
        dialogStopSession.setEnabled(false);
        games.clear();
        games.setEnabled(true);
        sessionDialog.close();


    }

    private void startSession(){
       Game game = games.getValue();
       if (game != null){
           startTime = LocalDateTime.now();
           timerLabel.setVisible(true);
           dialogStartSession.setEnabled(false);
           dialogStopSession.setEnabled(true);
           games.setEnabled(false);
           Notification.show("Session started for " + game.getTitle());
       } else {
           Notification.show("Please select a game!").addThemeVariants(NotificationVariant.LUMO_ERROR);
       }

    }


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        Map<String, List<String>> params = beforeEnterEvent.getLocation().getQueryParameters().getParameters();

        if (params.containsKey("gameId")) {
            params.get("gameId").stream().findFirst().ifPresent(id -> {
                try {
                    Long gameId = Long.parseLong(id);
                    Game game = gameService.findById(gameId);
                    if (game != null) {
                        games.setValue(game);
                        sessionDialog.open();
                    }
                } catch (NumberFormatException ignored) {
                }
            });
        }
    }
}
