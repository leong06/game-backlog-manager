package com.leong.events;

import com.leong.entity.Game;
import com.leong.ui.views.components.DeleteForm;
import com.vaadin.flow.component.ComponentEvent;

public class DeleteEvent extends ComponentEvent<DeleteForm> {

    private Game game;

    public DeleteEvent(DeleteForm source, Game given_game) {
        super(source, false);
        game = given_game;
    }

    public Game getGame() {
        return game;
    }
}
