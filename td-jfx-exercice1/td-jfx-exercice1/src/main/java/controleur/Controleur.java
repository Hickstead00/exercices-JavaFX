package controleur;

import facadeCreaFilm.FacadeScreen;

import facadeCreaFilm.GenreNotFoundException;
import facadeCreaFilm.NomFilmDejaExistantException;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import modeleCreaFilm.Film;
import vues.Ajout;
import vues.Menu;
import vues.TousLesFilms;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

public class Controleur implements Sujet {
    private Menu menu;
    private TousLesFilms tousLesFilms;
    private Ajout ajout;

    private Collection<Observateur> observateurs;

    private FacadeScreen facadeScreen;

    public Controleur(FacadeScreen facadeScreen, Stage stage) throws IOException {
        this.facadeScreen = facadeScreen;
        this.observateurs = new ArrayList<>();
        this.notifierAll();
        menu = Menu.creerVue(this,stage);
        tousLesFilms = TousLesFilms.creerVue(this,stage);
        ajout = Ajout.creerVue(this,stage);


    }

    private void showMenu() {
       menu.show();
    }

    public void showFilms(){

       tousLesFilms.show();
    }
    public void showAjout(){
        ajout.show();
    }


    public void run() {
        showMenu();
    }


    public void gotoConsulter() {
        showFilms();
    }

    public void gotoMenu() {
        showMenu();
    }

    public void creerFilm(String titre, String genre, String realisateur)  {
        try {
            facadeScreen.creerFilm(titre, realisateur,genre);
            notifierAll();
            showMenu();

        } catch (GenreNotFoundException e) {
            ajout.afficherErreur("Erreur de genre","Genre inexistant !");
            ajout.viderChamps();
            showAjout();
        }
        catch ( NomFilmDejaExistantException e) {
            ajout.afficherErreur("Erreur de film","Le titre du film existe déjà !");
            ajout.viderChamps();
            showAjout();
        }
}

    public void gotoAjout() {

        showAjout();
    }

    @Override
    public void ajouterObservateur(Observateur o) {
        this.observateurs.add(o);
    }

    @Override
    public void notifierAll() {
        this.observateurs.stream().forEach(e -> e.notifier());
    }

    public Collection<Film> getFilms(){
        return facadeScreen.getAllFilms();
    }
}
