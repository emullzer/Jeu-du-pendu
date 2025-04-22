package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;

public class ControleurIntro {

    @FXML
    private TextField champNom;
    
	private GestionJeu jeu;
    
 // private GestionOptions options; s'il on voulait comme champ options on pourrait le passer par le constructeur de la classe (comme pour jeu) cela permettrait d'effectuer les changements des options sur la page intro(ex taille caractère,...)
    

    public ControleurIntro(GestionJeu jeu) {
    	this.jeu =jeu;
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
    	String nom = champNom.getText().trim();
    	if(nom==null) {
        	jeu.setNomJoueur("");
        }
        else {jeu.setNomJoueur(nom);}
    	
    	Navigation.afficherJeu();  
    }
}