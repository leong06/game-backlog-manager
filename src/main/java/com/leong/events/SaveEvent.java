package com.leong.events;

import com.leong.entity.Game;
import com.leong.ui.views.components.GameForm;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.textfield.TextField;

public class SaveEvent extends ComponentEvent<GameForm> {

    private Game game;

    public SaveEvent(GameForm source, Game given_game) {
        super(source, false);
        game = given_game;

    }

    public Game getGame() {
        return game;
    }

}
