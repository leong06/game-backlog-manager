package com.leong.ui.views;

import com.leong.ui.views.components.MainLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "reviews", layout = MainLayout.class)
@PageTitle("Reviews")
public class ReviewView extends VerticalLayout {
    public ReviewView(){
        add(new H1("Reviews"));
    }
}
