package com.leong.ui.views;

import com.leong.entity.Game;
import com.leong.service.GameService;
import com.leong.ui.views.components.MainLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEvent;
import com.vaadin.flow.router.HasUrlParameter;
import com.vaadin.flow.router.Route;

@Route(value = "game", layout = MainLayout.class)
public class GameDetailView extends VerticalLayout implements HasUrlParameter<Long> {

    Long gameId;
    H1 idDisplay = new H1();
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
        gameId = parameter;
        this.idDisplay.setText("Game ID: " + gameId + "");
    }

    public GameDetailView(GameService gameService){
        this.gameService = gameService;
        getGameById(gameId);
        add(new H1("Game Detail View"));
        add(new H1(game.getTitle()));
        add(idDisplay);
    }

    private void getGameById(Long id){
       game = gameService.findById(id);
    }


}
