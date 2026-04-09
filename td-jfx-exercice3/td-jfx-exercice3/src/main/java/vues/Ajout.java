package vues;

import controleur.Controleur;
import controleur.ordres.EcouteurOrdre;
import controleur.ordres.LanceurOrdre;
import controleur.ordres.TypeOrdre;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import modeleCreaFilm.GenreFilm;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

public class Ajout implements VueInteractive, EcouteurOrdre {
    private Controleur controleur;
    private Scene scene;

    @FXML
    VBox mainVbox;

    @FXML
    TextField titre;
    @FXML
    ComboBox<GenreFilm> genre;
    @FXML
    TextField realisateur;

    public Parent getTop() {
        return mainVbox;
    }


    public static Ajout creerVue(GestionnaireVue gestionnaireVue)  {
        FXMLLoader fxmlLoader = new FXMLLoader(Ajout.class.getResource("ajout.fxml"));
        try {
            fxmlLoader.load();
        } catch (IOException e) {
            System.out.println("Probleme de construction de vue Formulaire");
        }

        Ajout vue = fxmlLoader.getController();
        gestionnaireVue.ajouterVueInteractive(vue);
        gestionnaireVue.ajouterEcouteurOrdre(vue);
        vue.setScene(new Scene(vue.getTop()));
        return vue;
    }

    public void gotomenu(ActionEvent actionEvent) {
        controleur.gotoMenu();
    }

    public  void chargerGenres(){
        this.genre.setItems(FXCollections.observableList(new ArrayList<>(controleur.getGenres())));
    }
    @Override
    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
        chargerGenres();

    }

    @Override
    public Controleur getControleur() {
        return this.controleur;
    }

    public void creerFilm(ActionEvent actionEvent) {
        this.getControleur().ajoutFilm(titre.getText(), realisateur.getText(), genre.getSelectionModel().getSelectedItem());
    }

    public void viderChamps() {
        titre.setText("");
        genre.getSelectionModel().clearSelection();
        realisateur.setText("");
    }

    public void afficherErreur(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR,message);
        alert.setTitle(titre);
        alert.showAndWait();

    }

    public void afficherConfirmation(String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,message);
        alert.setTitle("Confirmation");
        alert.showAndWait();
    }

    @Override
    public void setAbonnement(LanceurOrdre g) {
        g.abonnement(this,
                TypeOrdre.ERREUR_GENRENOTFOUND,
                TypeOrdre.ERREUR_TITREDEJAEXISTANT,
                TypeOrdre.DATA_NOUVEAU_FILM);
    }

    @Override
    public void traiter(TypeOrdre e) {
        switch (e) {
            case ERREUR_GENRENOTFOUND:{
                afficherErreur("Erreur Genre", "Genre non trouvé");
                break;
            }
            case ERREUR_TITREDEJAEXISTANT:{
                afficherErreur("Titre déjà existant","Le titre existe déjà");
                break;
            }
            case DATA_NOUVEAU_FILM:{
                afficherConfirmation("Le film" + titre.getText() + "à bien été crée !");
                break;
            }
        }
    }

    public Scene getScene() {
        return scene;
    }

    public void setScene(Scene scene) {
        this.scene = scene;
    }


}
