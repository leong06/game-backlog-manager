package com.leong.ui.views;

import com.leong.ui.views.components.MainLayout;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "sessions", layout = MainLayout.class)
@PageTitle("Sessions")
public class SessionView extends VerticalLayout {
    Button startSession;
    Dialog sessionDialog;

    public SessionView(){
        add(new H1("Sessions"));
        setToolbar();
        configureSessionDialog();
    }

    private void setToolbar(){
        startSession = new Button("New Session", new Icon(VaadinIcon.PLUS));
        startSession.addClickListener(e -> sessionDialog.open());

        HorizontalLayout toolbar = new HorizontalLayout(startSession);

        add(toolbar);
    }

    private void configureSessionDialog(){
        sessionDialog = new Dialog();
        sessionDialog.setHeaderTitle("Session");
        sessionDialog.add(new H1("Session Started"));
        this.add(sessionDialog);
    }



}
