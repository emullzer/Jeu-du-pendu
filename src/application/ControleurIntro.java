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
    
    private GestionJeu jeu;

    public ControleurIntro(GestionJeu jeu) {
    	this.jeu = jeu;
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
        try {
        	ControleurJeu cj = new ControleurJeu(jeu);
        	FXMLLoader loader = new FXMLLoader(getClass().getResource("/ressources/jeu.fxml"));
            
        	loader.setController(cj);
        	BorderPane root = loader.load();
        	
            Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
            
            String nom = champNom.getText().trim();
            cj.setNom(nom);
            stage.setScene(new Scene(root));
            
        } catch (IOException ex) {
            ex.printStackTrace();
            System.out.println("Erreur lors du chargement de la page de jeu.");
        }
    }
}