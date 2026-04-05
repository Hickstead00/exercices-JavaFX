package vues;

import controleur.Controleur;
import controleur.Observateur;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Callback;
import modeleCreaFilm.Film;

import java.io.IOException;
import java.util.Collection;
import java.util.Objects;

public class TousLesFilms extends Vue implements VueInteractive, Observateur {
    private Controleur controleur;
    public Parent getTop() {
        return mainVbox;
    }

    @FXML
    VBox mainVbox;

    @FXML
    ListView<Film> toutLesFilms;



    public static TousLesFilms creerVue(Controleur controleur, Stage stage) {
        FXMLLoader fxmlLoader = new FXMLLoader(TousLesFilms.class.getResource("tousLesFilms.fxml"));
        try {
            fxmlLoader.load();
        } catch (IOException e) {
            System.out.println("Probleme de construction de vue Formulaire");
        }
        TousLesFilms vue = fxmlLoader.getController();

        vue.setControleur(controleur);
        vue.setStage(stage);
        vue.setScene(new Scene(vue.getTop()));
        vue.customiserListView();
        return vue;

    }

    public void gotomenu(ActionEvent actionEvent) {
        controleur.gotoMenu();
    }


    @Override
    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
        controleur.ajouterObservateur(this);
    }


    public void show(){
        super.show();
    }

    @Override
    public void notifier() {
        Collection<Film> films = this.controleur.getFilms();
        this.toutLesFilms.setItems(FXCollections.observableArrayList(films));
    }

    private void customiserListView(){
        toutLesFilms.setCellFactory(new Callback<ListView<Film>, ListCell<Film>>() {
            @Override
            public ListCell<Film> call(ListView<Film> filmListView) {
                return new ListCell<>(){
                    @Override
                    protected void updateItem(Film film, boolean empty) {
                        if (!Objects.isNull(film)) {
                            this.setText(film.getTitre() + " - " + film.getGenre());
                        }
                    }
                };
            }
        });
    }

}
