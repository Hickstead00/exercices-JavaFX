package controleur.ordres;

public interface EcouteurOrdre {

    void traiter(TypeOrdre e);

    void setAbonnement(LanceurOrdre lanceurOrdre);

}
