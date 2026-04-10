package app;

import controleur.ControleurImpl;
import facadeLudotheque.FacadeLudotheque;
import facadeLudotheque.FacadeLudothequeImpl;
import javafx.application.Application;
import javafx.stage.Stage;
import vues.GestionnaireVue;
import vues.GestionnaireVueImpl;

public class AppFXML extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        GestionnaireVue gestionnaireVue = new GestionnaireVueImpl(stage);
        FacadeLudotheque facadeLudotheque = new FacadeLudothequeImpl();
        ControleurImpl controle = new ControleurImpl(gestionnaireVue, facadeLudotheque,
                (controleur, gestionnaireVue1) -> {
            //Propagation du contrôleur pour toutes les vues
            gestionnaireVue1.getVuesInteractives().stream().forEach(vueInteractive ->
                    vueInteractive.setControleur(controleur));
            // Inscription des écouteurs d'ordres
            gestionnaireVue1.getEcouteurOrdres().stream().forEach(ecouteurOrdre ->
                    ecouteurOrdre.setAbonnement(controleur));
        });
        controle.run();
    }

    public static void main(String[] args) {
        launch();
    }

}
