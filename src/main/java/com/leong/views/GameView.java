package com.leong.views;

import com.leong.entity.Game;
import com.leong.service.GameService;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

@Route("")
@PageTitle("Game View")
public class GameView extends VerticalLayout {
    private final GameService gameService;

    public GameView(GameService gameService) {
        this.gameService = gameService;
        add(new H1("Game View"));
        Grid<Game> gameGrid = new Grid<>(Game.class, false);
        gameGrid.addColumn(Game::getTitle).setHeader("Title");
        gameGrid.addColumn(Game::getPlatform).setHeader("Platform");
        gameGrid.addColumn(Game::getGenre).setHeader("Genre");
        gameGrid.addColumn(Game::getGameStatus).setHeader("Status");
        gameGrid.addColumn(Game::getBacklogPriority).setHeader("Backlog Priority");

        List<Game> games = gameService.findAll();
        gameGrid.setItems(games);
        this.add(gameGrid);

    }

}
