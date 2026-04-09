package controleur.ordres;

public interface EcouteurOrdre {

    void setAbonnement(LanceurOrdre g);
    void traiter(TypeOrdre e);
}
