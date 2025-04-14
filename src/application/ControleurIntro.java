package application;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.scene.Node;

public class ControleurIntro {

    @FXML
    private TextField champNom;

    public ControleurIntro() {
    }

    @FXML
    private void initialize() {
    	champNom.setTextFormatter(new TextFormatter<String>(change -> {
            if (change.getControlNewText().length() <= 10) {
                return change; 
            } else {
                return null; 
            }
        }));
    }

    @FXML
    public void traiterTouche(ActionEvent e) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ressources/jeu.fxml"));
        BorderPane root;
        try {
            root = loader.load();
            Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
            
            String nom = champNom.getText().trim();
            ControleurJeu cj = loader.getController();
            cj.setNom(nom);
            stage.setScene(new Scene(root));
        } catch (IOException ex) {
            ex.printStackTrace();
            System.out.println("Erreur lors du chargement de la page de jeu.");
        }
    }
}