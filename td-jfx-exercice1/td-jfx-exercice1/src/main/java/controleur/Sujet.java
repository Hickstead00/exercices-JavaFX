package controleur;

public interface Sujet {

    void ajouterObservateur(Observateur o);
    void notifierAll();

}
