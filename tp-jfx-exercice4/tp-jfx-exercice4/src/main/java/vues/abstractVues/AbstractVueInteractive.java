package vues.abstractVues;

import controleur.ControleurImpl;
import vues.VueInteractive;

public abstract class AbstractVueInteractive extends AbstractVue implements VueInteractive {

    private ControleurImpl controleurImpl;

    @Override
    public ControleurImpl getControleur() {
        return controleurImpl;
    }

    @Override
    public void setControleur(ControleurImpl controleurImpl) {
        this.controleurImpl = controleurImpl;
    }

}
