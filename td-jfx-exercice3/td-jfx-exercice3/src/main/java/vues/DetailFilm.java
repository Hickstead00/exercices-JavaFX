package vues;

import controleur.Controleur;
import controleur.ordres.EcouteurOrdre;
import controleur.ordres.LanceurOrdre;
import controleur.ordres.TypeOrdre;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import modeleCreaFilm.Film;

import java.io.IOException;

public class DetailFilm implements VueInteractive, EcouteurOrdre {

    private Controleur controleur;
    private Scene scene;

    @FXML
    private BorderPane borderPane;

    @FXML
    TextField titre;

    @FXML
    TextField realisateur;

    @FXML
    TextField genre;

    public static DetailFilm creerVue(GestionnaireVue gestionnaireVue){

        FXMLLoader fxmlLoader = new FXMLLoader(DetailFilm.class.getResource("detailFilm.fxml"));
        try{
            fxmlLoader.load();
        } catch (IOException e){
            throw new RuntimeException("Erreur de chargement");
        }

        DetailFilm detailFilm = fxmlLoader.getController();
        gestionnaireVue.ajouterVueInteractive(detailFilm);
        gestionnaireVue.ajouterEcouteurOrdre(detailFilm);
        detailFilm.setScene(new Scene(detailFilm.getTop()));
        return detailFilm;
    }

    public void setScene(Scene scene){
        this.scene = scene;
    }

    public Scene getScene(){
        return scene;
    }

    public Parent getTop(){
        return borderPane;
    }


    @Override
    public void setAbonnement(LanceurOrdre g) {
        g.abonnement(this,
                TypeOrdre.DATA_FILM_SELECT);
    }

    @Override
    public void traiter(TypeOrdre e) {
        switch (e){
            case DATA_FILM_SELECT:{
                Film film = this.getControleur().getFilmSelect();
                this.titre.setText(film.getTitre());
                this.realisateur.setText(film.getRealisateur());
                this.genre.setText(film.getGenre().toString());
                break;
            }
        }
    }

    @Override
    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }

    @Override
    public Controleur getControleur() {
        return controleur;
    }

    public void gotoTousLesFilms(){
        this.getControleur().gotoTousLesFilms();
    }
}
