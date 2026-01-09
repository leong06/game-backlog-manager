package com.leong.ui.views.components;

import com.leong.entity.Game;
import com.leong.events.DeleteEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.data.binder.Binder;

public class DeleteForm extends FormLayout {
    Button deleteButton;
    Button cancelButton;
    private Binder<Game> binder;

    public DeleteForm() {
        binder = new Binder<>(Game.class);
        deleteButton = new Button("Delete");
        deleteButton.addClickListener(event -> handleDelete());
        cancelButton = new Button("Cancel");

        add(deleteButton, cancelButton);
    }

    private void handleDelete(){
        Game game = binder.getBean();
        fireEvent(new DeleteEvent(DeleteForm.this, game));
    }

    public void setGame(Game game){
        binder.setBean(game);
    }


    public void addDeleteListener(ComponentEventListener<DeleteEvent> listener){
        addListener(DeleteEvent.class, listener);
    }

}
