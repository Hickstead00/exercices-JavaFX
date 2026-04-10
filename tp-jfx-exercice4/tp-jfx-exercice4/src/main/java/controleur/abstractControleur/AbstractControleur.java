package controleur.abstractControleur;

import controleur.Controleur;
import controleur.ordres.EcouteurOrdre;
import controleur.ordres.TypeOrdre;
import vues.GestionnaireVue;

import java.util.*;

public abstract class AbstractControleur implements Controleur {

    private GestionnaireVue abstractGestionnaireVue;
    private Map<TypeOrdre, Collection<EcouteurOrdre>> abonnees;

    public AbstractControleur(GestionnaireVue gestionnaireVue) {
        this.abstractGestionnaireVue = gestionnaireVue;
        this.abonnees = new HashMap<>();
        Arrays.stream(TypeOrdre.values()).forEach(t ->
        {this.abonnees.put(t, new ArrayList<>());});
    }

    public GestionnaireVue getGestionnaireVue() {
        return abstractGestionnaireVue;
    }

    @Override
    public void abonnement(EcouteurOrdre ecouteurOrdre, TypeOrdre... types) {
        Arrays.stream(types).forEach(t ->
                this.abonnees.get(t).add(ecouteurOrdre));
    }

    @Override
    public void fireOrdre(TypeOrdre e){
        this.abonnees.get(e).stream().forEach(ec -> ec.traiter(e));
    }

    public abstract void run();

}
