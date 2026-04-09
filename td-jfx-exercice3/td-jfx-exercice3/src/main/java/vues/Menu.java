package vues;

import controleur.Controleur;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.IOException;

public class Menu implements VueInteractive {

    @FXML
    private BorderPane borderPane;
    private Controleur controleur;
    private Scene scene;

    public static Menu creerVue(GestionnaireVue gestionnaireVue){
        FXMLLoader fxmlLoader = new FXMLLoader(Menu.class.getResource("menu.fxml"));
        try {
            fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException("Problème création vue");
        }
        Menu menu = fxmlLoader.getController();
        gestionnaireVue.ajouterVueInteractive(menu);
        menu.setScene(new Scene(menu.getTop()));
        return menu;
    }

    public Parent getTop(){
        return borderPane;
    }

    public Scene getScene(){
        return scene;
    }

    public void setScene(Scene scene){
        this.scene = scene;
    }


    @Override
    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }

    @Override
    public Controleur getControleur() {
        return controleur;
    }

    public void gotoAjoutFilm(ActionEvent actionEvent) {
        this.getControleur().gotoAjout();
    }

    public void gotoTouslesFilms(ActionEvent actionEvent) {
        this.getControleur().gotoTousLesFilms();
    }

}
