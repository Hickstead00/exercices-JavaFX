package vues;

import controleur.Controleur;
import controleur.Observateur;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Callback;
import modeleCreaFilm.Film;

import java.io.IOException;
import java.net.URL;
import java.util.Collection;
import java.util.Objects;

public class TousLesFilms implements VueInteractive, Observateur {
    private Stage stage;
    private Scene scene;
    private Controleur controleur;
    @FXML
    public ListView<Film> listeFilm;

    public static TousLesFilms creerVue(Controleur controleur, Stage stage) throws IOException {
        URL Location = TousLesFilms.class.getResource("/vues/TousLesFilms.fxml");
        FXMLLoader loader = new FXMLLoader(Location);

        try {
            BorderPane borderPane = loader.load();
            TousLesFilms vue = loader.getController();
            vue.setStage(stage);
            vue.setControleur(controleur);
            controleur.ajouterObservateur(vue);
            vue.setScene(new Scene(borderPane, 600, 600));
            vue.customiserListView();
            return vue;
        } catch (IOException e) {
            throw new RuntimeException("Problème FXML");
        }

    }

    private void customiserListView(){
        this.listeFilm.setCellFactory(new Callback<ListView<Film>, ListCell<Film>>() {
            @Override
            public ListCell<Film> call(ListView<Film> filmListView) {
                return new ListCell<Film>() {
                    @Override
                    protected void updateItem(Film film, boolean empty) {
                        if (!Objects.isNull(film)) {
                            this.setText(film.getTitre() + "-" + film.getRealisateur());
                        }
                    }
                };
            }
        });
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

    @Override
    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }

    public void show() {
        this.stage.setScene(scene);
        this.stage.show();
    }

    public void goToMenu(ActionEvent actionEvent) {
        controleur.gotoMenu();
    }

    @Override
    public void notifier() {
        Collection<Film> films = controleur.getFilms();
        this.listeFilm.setItems(FXCollections.observableArrayList(films));
    }
}
