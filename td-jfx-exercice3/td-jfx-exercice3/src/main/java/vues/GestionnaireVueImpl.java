package vues;

import controleur.ordres.LanceurOrdre;
import controleur.ordres.TypeOrdre;
import javafx.stage.Stage;

public class GestionnaireVueImpl extends GestionnaireVue {
    private Ajout ajout;
    private Menu menu;
    private TousLesFilms tousLesFilms;
    private DetailFilm detailFilms;

    public GestionnaireVueImpl(Stage stage) {
        super(stage);
        this.ajout = Ajout.creerVue(this);
        this.menu = Menu.creerVue(this);
        this.tousLesFilms = TousLesFilms.creerVue(this);
        this.detailFilms = DetailFilm.creerVue(this);
    }

    @Override
    public void setAbonnement(LanceurOrdre g){
        super.setAbonnement(g);
        g.abonnement(this,
                TypeOrdre.SHOW_MENU,
                TypeOrdre.SHOW_AJOUT_FILM,
                TypeOrdre.SHOW_TOUSLESFILMS,
                TypeOrdre.SHOW_DETAILFILM);
    }

    @Override
    public void traiter(TypeOrdre e) {
        switch (e) {
            case SHOW_MENU:{
                this.getStage().setScene(menu.getScene());
                break;
            }
            case SHOW_AJOUT_FILM:{
                this.getStage().setScene(ajout.getScene());
                break;
            }
            case SHOW_TOUSLESFILMS:{
                this.getStage().setScene(tousLesFilms.getScene());
                break;
            }
            case SHOW_DETAILFILM:{
                this.getStage().setScene(detailFilms.getScene());
                break;
            }
        }
        this.getStage().show();
    }
}
