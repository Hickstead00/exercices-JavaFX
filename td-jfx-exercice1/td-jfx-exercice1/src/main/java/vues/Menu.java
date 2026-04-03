package vues;

import controleur.Controleur;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Menu implements VueInteractive {
    private BorderPane pane;
    private Scene scene;
    private Stage stage;
    private Button buttonConsulter;
    private Button buttonAjouter;
    private Controleur controleur;

    public static Menu creerVue(Controleur controleur, Stage stage) {
        Menu menu = new Menu();
        menu.setStage(stage);
        menu.setControleur(controleur);
        menu.initialiserComposants();
        return menu;
    }

    private void initialiserComposants() {
        this.pane = new BorderPane();
        this.buttonAjouter = new Button("Ajouter");
        this.buttonConsulter = new Button("Consulter");

        this.buttonAjouter.setMaxWidth(Double.MAX_VALUE);
        this.buttonConsulter.setMaxWidth(Double.MAX_VALUE);

        this.buttonAjouter.setOnAction(e->controleur.gotoAjout());
        this.buttonConsulter.setOnAction(e->controleur.gotoConsulter());

        VBox vbox = new VBox();
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(20);
        vbox.getChildren().addAll(this.buttonAjouter, this.buttonConsulter);
        this.pane.setCenter(vbox);

        Label label = new Label("Menu");
        label.setFont(Font.font(32));
        this.pane.setTop(label);

        BorderPane.setAlignment(label, Pos.CENTER);
        BorderPane.setAlignment(vbox, Pos.CENTER);

        this.setScene(new Scene(this.pane, 600, 700));

    }

    public Scene getScene() {
        return this.scene;
    }

    @Override
    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }

    public void show() {
        this.stage.setScene(this.scene);
        this.stage.show();
    }

    public BorderPane getPane() {
        return pane;
    }

    public void setPane(BorderPane pane) {
        this.pane = pane;
    }

    public void setScene(Scene scene) {
        this.scene = scene;
    }

    public Stage getStage() {
        return stage;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }
}
