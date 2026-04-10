package controleur;

import vues.GestionnaireVue;

@FunctionalInterface
public interface ControleurSetUp {
    void setUp(ControleurImpl controleurImpl, GestionnaireVue gestionnaireVue);
}
