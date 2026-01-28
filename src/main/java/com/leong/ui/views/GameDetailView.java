package com.leong.ui.views;

import com.leong.entity.Game;
import com.leong.service.GameService;
import com.leong.service.IGDBService;
import com.leong.ui.views.components.MainLayout;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEvent;
import com.vaadin.flow.router.HasUrlParameter;
import com.vaadin.flow.router.Route;

@Route(value = "game", layout = MainLayout.class)
public class GameDetailView extends VerticalLayout implements HasUrlParameter<Long> {

    private final IGDBService iGDBService;
    Long gameId;
    H1 idDisplay = new H1(); // Only for testing purposes, will remove later
    private final GameService gameService;
    Game game;


    // Game properties
    Long id;
    String title;
    String platform;
    String genre;
    String status;
    String backlogPriority;

    @Override
    public void setParameter(BeforeEvent event, Long parameter){


        if (parameter != null){
            gameId = parameter;
            this.game = gameService.findById(gameId);
        }

        if (game != null){
            updateUI();
        } else {
            this.idDisplay.setText("Game not found!");
        }


    }

    public GameDetailView(GameService gameService, IGDBService iGDBService){
        this.gameService = gameService;
        add(new H1("Game Detail View"));
        add(idDisplay);
        this.iGDBService = iGDBService;
    }

    private void updateUI(){
        this.idDisplay.setText("Game ID: " + game.getId() + "");
        //add(new H1(game.getTitle()));
        setContent();
    }

    private void setContent(){
        add(new Span("Title: "+ game.getTitle() + "\n"));
        add(new Span("Genre: " + iGDBService.getGenre(game.getTitle()) + "\n"));
        add(new Span("Platform: "+ game.getPlatform() + "\n"));
        add(new Span("Status: "+ game.getGameStatus() + "\n"));
        add(new Span("Backlog Priority: "+ game.getBacklogPriority() + "\n"));
        add(new Span("Time to beat: " + iGDBService.getCompetionTime(game.getTitle()) + " hours"));

    }


    private void getGameById(Long id){
       game = gameService.findById(id);
    }


}
