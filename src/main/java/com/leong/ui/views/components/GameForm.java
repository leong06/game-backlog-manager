package com.leong.ui.views.components;

import com.leong.entity.Game;
import com.leong.enums.BacklogPriority;
import com.leong.enums.GameStatus;
import com.leong.enums.Platform;
import com.leong.events.SaveEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class GameForm extends FormLayout {
    TextField titleField;
    ComboBox<Platform> platformCombo;
    TextField genreCombo;
    // TO-DO: coverImage URL
    // TO-DO: steamAppID
    ComboBox<GameStatus>  gameStatusCombo;
    ComboBox<BacklogPriority> backlogPriorityCombo;
    private Binder<Game> binder;
    Button save_button;
    Button cancel_button;

    public GameForm() {
        titleField = new TextField("Title");
        platformCombo = new ComboBox<>("Platform");
        platformCombo.setItems(Platform.values());

        gameStatusCombo = new ComboBox<>("Game Status");
        gameStatusCombo.setItems(GameStatus.values());

        backlogPriorityCombo = new ComboBox<>("Backlog Priority");
        backlogPriorityCombo.setItems(BacklogPriority.values());
        save_button = new Button("Save");
        save_button.addClickListener(e -> handleSave());

        cancel_button = new Button("Cancel");

        add(titleField, platformCombo, gameStatusCombo, backlogPriorityCombo,  save_button, cancel_button);
        configureBinder();

    }

    private void configureBinder(){
        binder = new Binder<>(Game.class);
        binder.forField(titleField)
                .asRequired("Every game must have a title!")
                .bind(Game::getTitle, Game::setTitle);
        binder.forField(platformCombo)
                .asRequired("Every game must have a platform!")
                .bind(Game::getPlatform, Game::setPlatform);
        binder.forField(gameStatusCombo)
                .asRequired("Every game must have a gameStatus!")
                .bind(Game::getGameStatus, Game::setGameStatus);
        binder.forField(backlogPriorityCombo)
                .asRequired("Every game must have a gameStatus!")
                .bind(Game::getBacklogPriority, Game::setBacklogPriority);

    }

    private void handleSave(){
        if (binder.isValid()){
            Game game = binder.getBean(); // Gets the Game object that is being edited
            fireEvent(new SaveEvent(GameForm.this, game));
        } else {
            Notification.show("All fields are required!");
        }
    }

    public void setGame(Game game){
        binder.setBean(game); // Sets the binder to this specific Game object
    }

    // This method allows others to listen to this event
    public void addSaveListener(ComponentEventListener<SaveEvent> listener){
        addListener(SaveEvent.class, listener);
    }

}
