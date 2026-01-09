package com.leong.ui.views;

import com.leong.ui.views.components.MainLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "sessions", layout = MainLayout.class)
@PageTitle("Sessions")
public class SessionView extends VerticalLayout {
    public SessionView(){
        add(new H1("Sessions"));
    }
}
