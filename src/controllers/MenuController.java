package controllers;

import views.AlumnoView;
import views.MenuView;

public class MenuController {

    private MenuView view;

    public MenuController(MenuView view) {
        this.view = view;
    }

    public void abrirAlumnos() {
        new AlumnoView();
        view.dispose();
    }

}
