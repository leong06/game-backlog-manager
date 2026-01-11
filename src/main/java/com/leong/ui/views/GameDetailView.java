package com.leong.ui.views;

import com.leong.entity.Game;
import com.leong.service.GameService;
import com.leong.ui.views.components.MainLayout;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEvent;
import com.vaadin.flow.router.HasUrlParameter;
import com.vaadin.flow.router.Route;

@Route(value = "game", layout = MainLayout.class)
public class GameDetailView extends VerticalLayout implements HasUrlParameter<Long> {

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

    public GameDetailView(GameService gameService){
        this.gameService = gameService;
        add(new H1("Game Detail View"));
        add(idDisplay);
    }

    private void updateUI(){
        this.idDisplay.setText("Game ID: " + game.getId() + "");
        //add(new H1(game.getTitle()));
        setContent();
    }

    private void setContent(){
        add(new Text("Title: "+ game.getTitle()));
        add(new Text("Genre: "+ game.getGenre()));
        add(new Text("Platform: "+ game.getPlatform()));
        add(new Text("Status: "+ game.getGameStatus()));
        add(new Text("Backlog Priority: "+ game.getBacklogPriority()));
    }


    private void getGameById(Long id){
       game = gameService.findById(id);
    }


}
