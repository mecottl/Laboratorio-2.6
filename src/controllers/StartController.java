package controllers;

import views.MenuView;
import views.StartView;

public class StartController {

    private StartView view;

    public StartController(StartView view) {
        this.view = view;
    }

    public void iniciar() {
        view.dispose();
        new MenuView();   
    }
}
