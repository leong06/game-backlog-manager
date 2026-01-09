package com.leong.ui.views.components;

import com.leong.ui.views.*;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.router.Layout;

@Layout
public class MainLayout extends AppLayout {
    SideNav sideNav;
    DrawerToggle toggle;
    Scroller scroller;
    H1 title;

    public MainLayout() {
        createSideNav();
        addToDrawer(sideNav, scroller);
        addToNavbar(toggle, title);
    }

    private void createSideNav() {
        sideNav = new SideNav();
        toggle = new DrawerToggle();
        scroller = new Scroller(sideNav);

        title = new H1("SharkY's Backlog Manager");
        title.getStyle().set("font-size", "1.125rem").set("margin", "0");

        SideNavItem dashboardLink = new SideNavItem("Dashboard",
                DashboardView.class, VaadinIcon.DASHBOARD.create());
        SideNavItem gameListLink = new SideNavItem("Game List", GameView.class,
                VaadinIcon.LINES_LIST.create());
        SideNavItem sessionsLink = new SideNavItem("Sessions", SessionView.class, VaadinIcon.TIMER.create());
        SideNavItem reviewsLink = new SideNavItem("Reviews", ReviewView.class, VaadinIcon.STAR.create());
        SideNavItem logsLink = new SideNavItem("Logs", LogView.class, VaadinIcon.BOOKMARK.create());
        SideNavItem settingsLink = new SideNavItem("Settings", SettingsView.class, VaadinIcon.COG.create());
        SideNavItem aboutLink = new SideNavItem("About", AboutView.class, VaadinIcon.INFO.create());

        sideNav.addItem(dashboardLink, gameListLink, sessionsLink, reviewsLink, logsLink, settingsLink, aboutLink);

    }

}
