package vues;

import controleur.Controleur;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class Ajout implements VueInteractive {

    private Stage stage;
    private Scene scene;
    private Controleur controleur;
    @FXML
    private TextField titre;
    @FXML
    private TextField genre;
    @FXML
    private TextField realisateur;

    public static Ajout creerVue(Controleur controleur,Stage stage) throws IOException {
        URL location = Ajout.class.getResource("/vues/ajout.fxml");
        FXMLLoader loader = new FXMLLoader(location);

        try{
            BorderPane borderPane = loader.load();
            Ajout vue = loader.getController();
            vue.setStage(stage);
            vue.setControleur(controleur);
            vue.setScene(new Scene(borderPane, 600, 600));
            return vue;
        } catch (IOException e) {
            throw new RuntimeException("Problème FXML");
        }
    }

    @Override
    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }

    public void show() {
        this.stage.setScene(scene);
        this.stage.show();
    }

    public Stage getStage() {
        return stage;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public Scene getScene() {
        return scene;
    }

    public void setScene(Scene scene) {
        this.scene = scene;
    }

    public void enregistrerFilm(ActionEvent actionEvent) {
        String titreText = titre.getText();
        String genreText = genre.getText();
        String realisateurText = realisateur.getText();

        if(titreText.length() > 0 && genreText.length() > 0 && realisateurText.length() > 0) {
            controleur.creerFilm(titreText, genreText, realisateurText);
        } else {
            afficherErreur("Erreur","Toutes les informations sont obligatoires");
        }

    }

    public void afficherErreur(String titre, String message){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titre);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void viderChamps(){
        this.titre.setText("");
        this.genre.setText("");
        this.realisateur.setText("");
    }

    public void menu(ActionEvent actionEvent) {
        controleur.gotoMenu();
    }
}
