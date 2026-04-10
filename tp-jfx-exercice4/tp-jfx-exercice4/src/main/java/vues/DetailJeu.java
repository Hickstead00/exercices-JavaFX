package vues;

import controleur.ordres.EcouteurOrdre;
import controleur.ordres.LanceurOrdre;
import controleur.ordres.TypeOrdre;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import modeleLudotheque.Jeu;
import vues.abstractVues.AbstractVueInteractive;

import java.io.IOException;

public class DetailJeu extends AbstractVueInteractive implements EcouteurOrdre {

    @FXML
    private VBox vbox;

    @FXML
    private Label titre;

    @FXML
    private Label genre;

    @FXML
    private TextArea description;

    public static DetailJeu creer(GestionnaireVue gestionnaireVue){
        FXMLLoader fxmlLoader = new FXMLLoader(DetailJeu.class.getResource("/detailJeu.fxml"));
        try {
            fxmlLoader.load();
            DetailJeu vue = fxmlLoader.getController();
            vue.initialisation();
            gestionnaireVue.ajouterVueInteractive(vue);
            gestionnaireVue.ajouterEcouteurOrdre(vue);
            return vue;
        } catch (IOException e) {
            throw new RuntimeException("Erreur creation de la page");
        }
    }

    @Override
    public void traiter(TypeOrdre e) {
        switch (e){
            case DATA_JEUX_SELECT:{
                Jeu jeu = this.getControleur().getJeuSelect();
                titre.setText(jeu.getNomJeu());
                genre.setText(String.valueOf(jeu.getCategorieJeu()));
                description.setText(jeu.getResume());
                break;
            }
        }
    }

    @Override
    public void setAbonnement(LanceurOrdre lanceurOrdre) {
        lanceurOrdre.abonnement(this,
                TypeOrdre.DATA_JEUX_SELECT);
    }

    @Override
    public Parent getTopParent() {
        return vbox;
    }


    public void retourFormulaire(ActionEvent actionEvent) {
        this.getControleur().retourFormulaire();
    }
}
