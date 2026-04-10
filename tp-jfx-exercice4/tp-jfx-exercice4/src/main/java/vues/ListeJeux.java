package vues;

import controleur.ordres.EcouteurOrdre;
import controleur.ordres.LanceurOrdre;
import controleur.ordres.TypeOrdre;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import modeleLudotheque.Jeu;
import vues.abstractVues.AbstractVueInteractive;

import java.io.IOException;
import java.util.Objects;

public class ListeJeux extends AbstractVueInteractive implements EcouteurOrdre{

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
            gestionnaireVue.ajouterEcouteurOrdre(vue);
            vue.customize();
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

    public void peuplerJeu(){
        listeJeux.getItems().clear();
        listeJeux.getItems().addAll(this.getControleur().getJeuByGenre());
    }

    @Override
    public void traiter(TypeOrdre e) {
        switch (e){
            case DATA_JEUX: {
                peuplerJeu();
                break;
            }
            case DATA_JEUX_SELECT:

        }

    }

    @Override
    public void setAbonnement(LanceurOrdre lanceurOrdre) {
        lanceurOrdre.abonnement(this,
                TypeOrdre.DATA_JEUX,
                TypeOrdre.DATA_JEUX_SELECT);
    }

    private void customize(){
        listeJeux.setCellFactory(param -> new ListCell<Jeu>() {
            @Override
            protected void updateItem(Jeu jeu, boolean empty) {
                super.updateItem(jeu, empty);
                if (empty || jeu == null || jeu.getNomJeu() == null) {
                    setText("");
                } else {
                    setText(jeu.getNomJeu());
                }
            }
        });

        listeJeux.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                Jeu jeu = listeJeux.getSelectionModel().getSelectedItem();
                if (Objects.nonNull(jeu)){
                    this.getControleur().setJeuSelect(jeu);
                }
            }
        });

    }
}
