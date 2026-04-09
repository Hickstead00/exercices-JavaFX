package vues;

import controleur.Controleur;
import controleur.ordres.EcouteurOrdre;
import controleur.ordres.LanceurOrdre;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Collection;

public abstract class GestionnaireVue implements EcouteurOrdre {
    private Stage stage;
    private Collection<EcouteurOrdre> ecouteurOrdres;
    private Collection<VueInteractive> vueInteractives;
    public Stage getStage() {
        return stage;
    }
    public GestionnaireVue(Stage stage) {
        this.stage = stage;
        ecouteurOrdres = new ArrayList<>();
        vueInteractives = new ArrayList<>();
    }

    @Override
    public void setAbonnement(LanceurOrdre g) {
        this.ecouteurOrdres.stream().forEach(e -> {e.setAbonnement(g);});
    }

    public Collection<VueInteractive> getVueInteractives() {
        return vueInteractives;
    }

    public void ajouterVueInteractive(VueInteractive vueInteractive){
        this.vueInteractives.add(vueInteractive);
    }

    public void ajouterEcouteurOrdre(EcouteurOrdre ecouteurOrdre){
        ecouteurOrdres.add(ecouteurOrdre);
    }

    public void setControleur(Controleur c){
        vueInteractives.stream().forEach(v -> {v.setControleur(c);});
    }


}
