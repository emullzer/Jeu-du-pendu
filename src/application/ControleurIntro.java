package application;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.scene.Node;


public class ControleurIntro {
	@FXML
	private Button jouer;
	
	@FXML
	private Label commentaire;
	
	
	
	public ControleurIntro() {
		
	}
	
	@FXML
	private void initialize(){
		
	}
	
	
	
	@FXML
	public void traiterTouche(ActionEvent e) {
	    FXMLLoader loader = new FXMLLoader(getClass().getResource("/ressources/jeu.fxml"));
	    BorderPane root;
	    try {
	        root = loader.load();
	        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
	        stage.setScene(new Scene(root,600,400));
	        stage.show();

	    } catch (IOException ex) {
	        ex.printStackTrace();
	        System.out.println("Erreur lors du chargement de la page de jeu.");
	    }
	}
	
	
}
