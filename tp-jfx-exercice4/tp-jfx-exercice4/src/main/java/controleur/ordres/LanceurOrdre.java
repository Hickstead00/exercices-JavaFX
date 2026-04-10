package controleur.ordres;

public interface LanceurOrdre {

    void abonnement (EcouteurOrdre ecouteurOrdre, TypeOrdre... typeOrdres);

    void fireOrdre(TypeOrdre e);

}
