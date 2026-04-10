package controleur;

import controleur.abstractControleur.AbstractControleur;
import facadeLudotheque.FacadeLudotheque;
import vues.GestionnaireVue;

public class ControleurImpl extends AbstractControleur {

    private FacadeLudotheque facadeLudotheque;

    public ControleurImpl(GestionnaireVue gestionnaireVue, FacadeLudotheque facadeLudotheque, ControleurSetUp controleurSetUp) {
        super(gestionnaireVue);
        this.facadeLudotheque = facadeLudotheque;
        controleurSetUp.setUp(this, getGestionnaireVue());
    }

    @Override
    public void run(){

    }
}
