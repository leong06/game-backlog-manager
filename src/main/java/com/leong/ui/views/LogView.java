package com.leong.ui.views;

import com.leong.ui.views.components.MainLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "logs", layout = MainLayout.class)
@PageTitle("Logs")
public class LogView extends VerticalLayout {
    public LogView() {
        add(new H1("Logs"));
    }
}
