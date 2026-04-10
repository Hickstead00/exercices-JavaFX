package controleur;

import controleur.abstractControleur.AbstractControleur;
import controleur.ordres.TypeOrdre;
import facadeLudotheque.CategorieNotFoundException;
import facadeLudotheque.FacadeLudotheque;
import facadeLudotheque.InformationManquanteException;
import facadeLudotheque.JeuDejaExistant;
import modeleLudotheque.Jeu;
import vues.GestionnaireVue;

import java.util.Collection;

public class ControleurImpl extends AbstractControleur {

    private FacadeLudotheque facadeLudotheque;
    private String genreCourant;
    private Jeu jeuSelect;

    public ControleurImpl(GestionnaireVue gestionnaireVue, FacadeLudotheque facadeLudotheque, ControleurSetUp controleurSetUp) {
        super(gestionnaireVue);
        this.facadeLudotheque = facadeLudotheque;
        controleurSetUp.setUp(this, getGestionnaireVue());
    }

    @Override
    public void run(){
        fireOrdre(TypeOrdre.SHOW_FORMULAIRE);
    }

    public void enregistrerJeu(String titre, String categorie, String description) {
        try {
            this.facadeLudotheque.ajoutJeu(titre, categorie, description);
            this.genreCourant = categorie;
            fireOrdre(TypeOrdre.DATA_JEUX);
            fireOrdre(TypeOrdre.SHOW_LISTE_JEUX_BY_GENRE);
        } catch (JeuDejaExistant e) {
            fireOrdre(TypeOrdre.ERREUR_JEU_DEJA_EXISTANT);
        } catch (CategorieNotFoundException e) {
            throw new RuntimeException(e);
        } catch (InformationManquanteException e) {
            fireOrdre(TypeOrdre.ERREUR_INFORMATION_MANQUANTE);
        }
    }

    public void retourFormulaire() {
        this.fireOrdre(TypeOrdre.SHOW_FORMULAIRE);
    }

    public Collection<String> getGenres() {
        return this.facadeLudotheque.getAlls();
    }

    public Collection<Jeu> getJeuByGenre() {
        try {
            return this.facadeLudotheque.getJeuxDuneCategorie(genreCourant);
        } catch (CategorieNotFoundException e) {
            fireOrdre(TypeOrdre.ERREUR_CATEGORIE_INEXISTANTE);
            return null;
        }
    }

    public String getGenreCourant() {
        return this.genreCourant;
    }

    public void setJeuSelect(Jeu jeuSelect){
        this.jeuSelect = jeuSelect;
        fireOrdre(TypeOrdre.DATA_JEUX_SELECT);
        fireOrdre(TypeOrdre.SHOW_DETAIL_JEU);
    }

    public Jeu getJeuSelect() {
        return this.jeuSelect;
    }
}
