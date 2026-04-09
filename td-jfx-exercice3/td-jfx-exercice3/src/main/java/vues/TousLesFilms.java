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
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import modeleCreaFilm.Film;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

public class TousLesFilms implements VueInteractive, EcouteurOrdre {
    private Controleur controleur;

    @FXML
    VBox mainVbox;

    @FXML
    ListView<Film> lesFilms;

    private Scene scene;

    public Parent getTop() {
        return mainVbox;
    }

    public static TousLesFilms creerVue(GestionnaireVue gestionnaireVue) {
        FXMLLoader fxmlLoader = new FXMLLoader(TousLesFilms.class.getResource("tousLesFilms.fxml"));
        try {
            fxmlLoader.load();
        } catch (IOException e) {
            System.out.println("Probleme de construction de vue Formulaire");
        }
        TousLesFilms vue = fxmlLoader.getController();
        gestionnaireVue.ajouterVueInteractive(vue);
        gestionnaireVue.ajouterEcouteurOrdre(vue);
        vue.setScene(new Scene(vue.getTop()));
        vue.customize();
        return vue;

    }

    public void gotomenu(ActionEvent actionEvent) {
        controleur.gotoMenu();
    }


    public void setScene(Scene scene) {
        this.scene = scene;
    }

    public Scene getScene() {
        return scene;
    }

    @Override
    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }


    @Override
    public Controleur getControleur() {
        return this.controleur;
    }

    @Override
    public void setAbonnement(LanceurOrdre g) {
        g.abonnement(this,
                TypeOrdre.DATA_NOUVEAU_FILM,
                TypeOrdre.DATA_INITFILM);
    }

    private void customize(){
        lesFilms.setCellFactory(param -> new ListCell<Film>(){
            @Override
            protected void updateItem(Film film, boolean empty) {
                super.updateItem(film, empty);
                if (empty || film == null || film.getTitre() == null) {
                    setText("");
                } else {
                    setText(film.getTitre() + " " + film.getRealisateur());
                }
            }
        });

        lesFilms.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                Film film = lesFilms.getSelectionModel().getSelectedItem();
                if (Objects.nonNull(film)) {
                    this.controleur.setFilmSelect(film);
                }
            }
        });

    }

    @Override
    public void traiter(TypeOrdre e) {
        switch (e) {
            case DATA_NOUVEAU_FILM:{
                Collection<Film> films = this.getControleur().getAllFilms();
                lesFilms.setItems(FXCollections.observableArrayList(films));
                break;
            }
            case DATA_INITFILM:{
                Collection<Film> films = this.getControleur().getAllFilms();
                lesFilms.setItems(FXCollections.observableArrayList(films));
                break;
            }
        }
    }
}
