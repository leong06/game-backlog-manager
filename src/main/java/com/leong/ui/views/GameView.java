package com.leong.ui.views;

import com.leong.entity.Game;
import com.leong.events.SaveEvent;
import com.leong.service.GameService;
import com.leong.ui.views.components.GameForm;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.contextmenu.GridContextMenu;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.util.List;

@Route("")
@PageTitle("Game View")
public class GameView extends VerticalLayout {
    private final GameService gameService;
    private Button save_button;
    private Dialog add_game_dialog;
    private GameForm gameForm;
    private Grid<Game> gameGrid;
    private GridContextMenu<Game> gameGridContextMenu;


    public GameView(GameService gameService) {
        this.gameService = gameService;
        this.gameForm = new GameForm();

        gameForm.addSaveListener(saveEvent -> {
           Game game = saveEvent.getGame();
           gameService.save(game);
           add_game_dialog.close();
           Notification.show("Game successfully saved!");
           gameGrid.setItems(gameService.findAll());
        });

        configureToolbar();
        configureGrid();
        configureAddDialog();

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

        });

        this.add(gameGrid);



    }

    private void configureToolbar(){
        add(new H1("Game View"));
        save_button = new Button("Add new game");
        save_button.addClickListener(e -> {
            gameForm.setGame(new Game());
            add_game_dialog.open();
        });
        this.add(save_button);
    }

    private void configureAddDialog(){
        add_game_dialog = new Dialog();
        add_game_dialog.setHeaderTitle("Add New Game");
        add_game_dialog.add(gameForm);
        this.add(add_game_dialog);
    }




}
