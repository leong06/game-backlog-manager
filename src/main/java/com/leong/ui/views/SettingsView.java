package com.leong.ui.views;

import com.leong.ui.views.components.MainLayout;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.page.ColorScheme;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "settings", layout = MainLayout.class)
@PageTitle("Settings")
public class SettingsView extends VerticalLayout {

    Checkbox themeToggle;

    public SettingsView(){
        themeToggle = new Checkbox("Dark Theme");
        themeToggle.addValueChangeListener(event -> {
            setTheme();
        });
        add(new H1("Settings"));
        add(themeToggle);
    }

    private void setTheme(){
        UI.getCurrentOrThrow().getPage().setColorScheme(ColorScheme.Value.DARK);
    }
}
