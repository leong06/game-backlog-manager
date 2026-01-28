package com.leong.ui.views;

import com.leong.entity.Game;
import com.leong.events.SaveEvent;
import com.leong.service.GameService;
import com.leong.ui.views.components.DeleteForm;
import com.leong.ui.views.components.GameForm;
import com.leong.ui.views.components.MainLayout;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.contextmenu.GridContextMenu;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

import java.util.List;
import java.util.Map;

@Route(value = "gameList", layout = MainLayout.class)
@PageTitle("Game List")
public class GameView extends VerticalLayout {
    private final GameService gameService;
    private Button save_button;
    private TextField grid_search;
    private Dialog add_game_dialog;
    private Dialog delete_game_dialog;
    private GameForm gameForm;
    private DeleteForm deleteForm; // TO-DO: refactor this to confirm dialog
    private Grid<Game> gameGrid;
    private GridContextMenu<Game> gameGridContextMenu;


    public GameView(GameService gameService) {
        this.gameService = gameService;
        this.gameForm = new GameForm();
        this.deleteForm = new DeleteForm();
        // Handle game saving
        gameForm.addSaveListener(saveEvent -> {
           Game game = saveEvent.getGame();
           gameService.save(game);
           add_game_dialog.close();
           Notification.show("Game successfully saved!");
           gameGrid.setItems(gameService.findAll());
        });
        // Handle game deletion
        deleteForm.addDeleteListener(deleteEvent -> {
            Game game = deleteEvent.getGame();
            gameService.deleteById(game.getId());
            delete_game_dialog.close();
            Notification.show("Game successfully deleted!");
            gameGrid.setItems(gameService.findAll());
        });

        configureToolbar();
        configureGrid();
        configureAddDialog();
        configureDeleteDialog();

    }

    private void configureGrid(){
        gameGrid = new Grid<>(Game.class, false);
        gameGrid.addColumn(Game::getTitle).setHeader("Title");
        gameGrid.addColumn(Game::getPlatform).setHeader("Platform");
        gameGrid.addColumn(Game::getGenre).setHeader("Genre");
        gameGrid.addColumn(Game::getGameStatus).setHeader("Status");
        gameGrid.addColumn(Game::getBacklogPriority).setHeader("Backlog Priority");
        List<Game> games = gameService.findAll();
        gameGrid.setItems(games);

        gameGridContextMenu = gameGrid.addContextMenu();
        gameGridContextMenu.addItem("Edit Game",
                event -> {
               Game game =  event.getItem().orElse(null);
               gameForm.setGame(game);
               add_game_dialog.open();
        });
        gameGridContextMenu.addItem("Delete Game", event -> {
                    // Open up delete_game_dialog
            deleteForm.setGame(event.getItem().orElse(null));
            delete_game_dialog.open();
                    // Remove the game from the database --> get the ID of the row where the user clicked
        });
        gameGridContextMenu.addItem("View details", event -> {
            Game game = event.getItem().orElse(null);
            assert game != null;
            Long gameId = game.getId();
            this.getUI().ifPresent(ui -> ui.navigate("game/" + gameId));
        });

        gameGridContextMenu.addItem("Log a session", event -> {
            // TO-DO: implement this
            // Game ID gets copied -> SessionView opens up with the dialog already open and the game already selected from the ComboBox
            event.getItem().ifPresent(game -> this.getUI().ifPresent(ui -> ui.navigate("sessions", QueryParameters.simple(Map.of("gameId", game.getId().toString())))));
        });


        this.add(gameGrid);



    }

    private void configureToolbar(){
        add(new H1("Game List"));
        grid_search = new TextField("Filter game");
        grid_search.setValueChangeMode(ValueChangeMode.EAGER); // Updates the grid without the user hitting enter
        grid_search.addValueChangeListener(event -> {
           String search = event.getValue();
           gameGrid.setItems(gameService.findByTitleContainingIgnoreCase(search));

        });

        save_button = new Button("Add new game");
        save_button.addClickListener(e -> {
            gameForm.setGame(new Game());
            add_game_dialog.open();
        });
        this.add(save_button, grid_search);
    }

    private void configureAddDialog(){
        add_game_dialog = new Dialog();
        add_game_dialog.setHeaderTitle("Add New Game");
        add_game_dialog.add(gameForm);
        this.add(add_game_dialog);
    }

    private void configureDeleteDialog(){
        delete_game_dialog = new Dialog();
        delete_game_dialog.setHeaderTitle("Delete Game");
        delete_game_dialog.add(new H3("Are you sure you want to delete this game?"));
        delete_game_dialog.add(deleteForm);
        this.add(delete_game_dialog);
    }




}
