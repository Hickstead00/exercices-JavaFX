package vues;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import modeleLudotheque.Jeu;
import vues.abstractVues.AbstractVueInteractive;

import java.io.IOException;

public class ListeJeux extends AbstractVueInteractive {

    @FXML
    private VBox vbox;

    @FXML
    private ListView<Jeu> listeJeux;

    public static ListeJeux creer(GestionnaireVue gestionnaireVue){
        FXMLLoader fxmlLoader = new FXMLLoader(ListeJeux.class.getResource("/listeJeu.fxml"));
        try{
            fxmlLoader.load();
            ListeJeux vue = fxmlLoader.getController();
            vue.initialisation();
            gestionnaireVue.ajouterVueInteractive(vue);
            return vue;
        } catch (IOException e){
            throw new RuntimeException("Erreur lors du chargement de la page");
        }
    }


    @Override
    public Parent getTopParent() {
        return vbox;
    }

    public void retourFormulaire(ActionEvent actionEvent) {
        this.getControleur().retourFormulaire();
    }
}
