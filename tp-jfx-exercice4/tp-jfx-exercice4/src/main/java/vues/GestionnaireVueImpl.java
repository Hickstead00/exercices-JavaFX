package vues;

import controleur.ordres.LanceurOrdre;
import controleur.ordres.TypeOrdre;
import javafx.stage.Stage;
import vues.abstractVues.AbstractGestionnaireVue;

public class GestionnaireVueImpl extends AbstractGestionnaireVue {

    private Formulaire formulaire;
    private ListeJeux listeJeux;
    private DetailJeu detailJeu;

    public GestionnaireVueImpl(Stage stage) {
        super(stage);
        formulaire = Formulaire.creer(this);
        listeJeux = ListeJeux.creer(this);
        detailJeu = DetailJeu.creer(this);
    }

    @Override
    public void traiter(TypeOrdre e) {
        switch (e) {
            case SHOW_FORMULAIRE:{
                this.getStage().setScene(this.formulaire.getScene());
                this.getStage().show();
                break;
            }
            case SHOW_LISTE_JEUX_BY_GENRE:{
                this.getStage().setScene(this.listeJeux.getScene());
                this.getStage().show();
                break;
            }
            case SHOW_DETAIL_JEU:{
                this.getStage().setScene(this.detailJeu.getScene());
                this.getStage().show();
                break;
            }
        }
    }

    @Override
    public void setAbonnement(LanceurOrdre lanceurOrdre) {
        lanceurOrdre.abonnement(this,
                TypeOrdre.SHOW_FORMULAIRE,
                TypeOrdre.SHOW_LISTE_JEUX_BY_GENRE,
                TypeOrdre.SHOW_DETAIL_JEU);
    }
}
