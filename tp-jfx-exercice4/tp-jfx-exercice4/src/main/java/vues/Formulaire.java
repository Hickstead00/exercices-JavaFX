package vues;

import controleur.ControleurImpl;
import controleur.ordres.EcouteurOrdre;
import controleur.ordres.LanceurOrdre;
import controleur.ordres.TypeOrdre;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.VBox;
import modeleLudotheque.CategorieJeu;
import vues.abstractVues.AbstractVueInteractive;

import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import java.io.IOException;
import java.util.ArrayList;

public class Formulaire extends AbstractVueInteractive implements EcouteurOrdre {

    @FXML
    private VBox vbox;

    @FXML
    private TextField nom;

    @FXML
    private ComboBox<String> genre;

    @FXML
    private TextArea description;

    public static Formulaire creer(GestionnaireVue gestionnaireVue){
        FXMLLoader fxmlLoader = new FXMLLoader(Formulaire.class.getResource("/formulaire.fxml"));
        try {
            fxmlLoader.load();
            Formulaire vue = fxmlLoader.getController();
            vue.initialisation();
            gestionnaireVue.ajouterVueInteractive(vue);
            gestionnaireVue.ajouterEcouteurOrdre(vue);
            return vue;
        } catch (IOException e) {
            throw new RuntimeException("Erreur lors de la création de la page");
        }
    }

    private void chargerGenres(){
        this.genre.setItems(FXCollections.observableList(new ArrayList<>(this.getControleur().getGenres())));
    }

    @Override
    public Parent getTopParent() {
        return vbox;
    }

    public void enregistrerJeu(ActionEvent actionEvent) {
        this.getControleur().enregistrerJeu(nom.getText(), genre.getSelectionModel().getSelectedItem(), description.getText());
    }

    @Override
    public void setControleur(ControleurImpl controleurImpl) {
        super.setControleur(controleurImpl);
        chargerGenres();
    }

    private void messageErreur(String titre, String message){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titre);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @Override
    public void traiter(TypeOrdre e) {
        switch (e){
            case ERREUR_JEU_DEJA_EXISTANT:{
                messageErreur("Jeu déjà existant", "Le jeu existe déjà");
                resetChamps();
                break;
            }
            case ERREUR_INFORMATION_MANQUANTE:{
                messageErreur("Information manquante", "Des champs ne sont pas remplis");
                break;
            }
        }
    }

    @Override
    public void setAbonnement(LanceurOrdre lanceurOrdre) {
        lanceurOrdre.abonnement(this,
                TypeOrdre.ERREUR_INFORMATION_MANQUANTE,
                TypeOrdre.ERREUR_JEU_DEJA_EXISTANT);

    }

    private void resetChamps(){
        nom.setText("");
        genre.getSelectionModel().clearSelection();
        description.setText("");
    }
}
