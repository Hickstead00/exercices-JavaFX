package controleur;

import controleur.ordres.EcouteurOrdre;
import controleur.ordres.LanceurOrdre;
import controleur.ordres.TypeOrdre;
import facadeCreaFilm.FacadeScreen;
import facadeCreaFilm.FacadeScreenImpl;
import facadeCreaFilm.GenreNotFoundException;
import facadeCreaFilm.NomFilmDejaExistantException;
import javafx.stage.Stage;
import modeleCreaFilm.Film;
import modeleCreaFilm.GenreFilm;
import vues.Ajout;
import vues.GestionnaireVue;
import vues.Menu;
import vues.TousLesFilms;

import java.util.*;

public class Controleur implements LanceurOrdre {
    private FacadeScreen facadeScreen;
    private Map<TypeOrdre, Collection<EcouteurOrdre>> abonnes;
    private Film filmSelect;

    public Controleur(GestionnaireVue gestionnaireVue) {
        this.abonnes = new HashMap<>();
        Arrays.stream(TypeOrdre.values()).forEach(typeOrdre -> {this.abonnes.put(typeOrdre, new ArrayList<>());});
        this.facadeScreen = new FacadeScreenImpl();
        gestionnaireVue.setControleur(this);
        gestionnaireVue.setAbonnement(this);
    }

    public void run() {
        fireOrdre(TypeOrdre.SHOW_MENU);
    }

    @Override
    public void abonnement(EcouteurOrdre ecouteurOrdre, TypeOrdre... types) {
        Arrays.stream(types).forEach(typeOrdre ->
        {this.abonnes.get(typeOrdre).add(ecouteurOrdre);});
    }

    @Override
    public void fireOrdre(TypeOrdre e) {
        this.abonnes.get(e)
                .stream()
                .forEach(abonne -> abonne.traiter(e));
    }

    public void gotoMenu(){
        this.fireOrdre(TypeOrdre.SHOW_MENU);
    }

    public void gotoTousLesFilms(){
        fireOrdre(TypeOrdre.DATA_INITFILM);
        this.fireOrdre(TypeOrdre.SHOW_TOUSLESFILMS);
    }

    public void gotoAjout(){
        this.fireOrdre(TypeOrdre.SHOW_AJOUT_FILM);
    }

    public Collection<GenreFilm> getGenres(){
        return facadeScreen.getAllGenres();
    }

    public void ajoutFilm(String titre, String realisateur, GenreFilm genre){
        try{
            facadeScreen.creerFilm(titre, realisateur, genre);
            fireOrdre(TypeOrdre.DATA_NOUVEAU_FILM);
            gotoTousLesFilms();
        } catch (GenreNotFoundException e) {
            fireOrdre(TypeOrdre.ERREUR_GENRENOTFOUND);
        } catch (NomFilmDejaExistantException e) {
            fireOrdre(TypeOrdre.ERREUR_TITREDEJAEXISTANT);
        }
    }


    public Collection<Film> getAllFilms() {
        return facadeScreen.getAllFilms();
    }

    public Film getFilmSelect(){
        return filmSelect;
    }

    public void setFilmSelect(Film filmSelect){
        this.filmSelect = filmSelect;
        fireOrdre(TypeOrdre.DATA_FILM_SELECT);
        fireOrdre(TypeOrdre.SHOW_DETAILFILM);
    }

    public void initFilms(){
        fireOrdre(TypeOrdre.DATA_INITFILM);
    }

}
