package application;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;

import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;
import javafx.util.Duration;

public class ControleurJeu {

    @FXML
    private BorderPane rootPane;

    @FXML
    private Label labelMot;

    @FXML
    private ImageView imagePendu;

    @FXML
    private Label commentaire;

    @FXML
    private Label affichageErreurs;

    private StringBuilder affichageMot;

    private GestionJeu jeu;
	private GestionOptions options; 

    public ControleurJeu(GestionJeu jeu, GestionOptions options) {
    	this.jeu = jeu;
    	this.options = options;
    }

    @FXML
    private void initialize() throws IOException {  
    	jeu.ConstruireDico(options.getDico());	
        jeu.InitialiserPartie();
        jeu.setNbMaxErreurs(6);
        jeu.setMotMystere(jeu.getMotMystere().toUpperCase());
        

        Image image = new Image(getClass().getResource("/ressources/images/"+ options.getPotence().toString() +"_0.png").toString());
        imagePendu.setImage(image);
        
        commentaire.setText("Choisissez votre première lettre !");
        affichageErreurs.setText("Nombre de lettres erronées :  0 / 6");

        affichageMot = new StringBuilder();
        for (int i = 0; i < jeu.getMotMystere().length(); i++) {
            affichageMot.append("_ ");
        }
        labelMot.setText(affichageMot.toString());
        labelMot.setFont(new Font("System",options.getTaillePolice()));

        rootPane.setOnKeyPressed(event -> {
            String touche = event.getText().toUpperCase();

            if (jeu.CaractereAutorise(touche)) {
                traiterLettre(touche.charAt(0));
            }
        });
        Platform.runLater(() -> rootPane.requestFocus());
    }

    @FXML
    public void ChoisirLettre(ActionEvent event) {
        Button b = (Button) event.getSource();
        char lettreChoisie = b.getText().charAt(0);
        b.setVisible(false);

        traiterLettre(lettreChoisie);
    }

    private void traiterLettre(char lettreChoisie) {
        if (jeu.getLettresDejaDonnees().indexOf(lettreChoisie) != -1) {
            return;
        }

        jeu.MemoriserLettreChoisie(lettreChoisie);

        Vector<Integer> positions = new Vector<>();
        int nbTrouvees = jeu.ChercherLettreDansMot(lettreChoisie, positions);

        if (nbTrouvees == 0) {
            jeu.MAJNbErreurs();

            Image image = new Image(getClass().getResource("/ressources/images/"+ options.getPotence().toString()+"_" + jeu.getNbErreurs() + ".png").toString());
            imagePendu.setImage(image);
            
            commentaire.setText("Dommage " + jeu.getNomJoueur() + "! La lettre n'est pas présente dans le mot ! Il vous reste "
                    + (jeu.getNbMaxErreurs() - jeu.getNbErreurs()) + " erreurs... Essayez encore !");
            
            affichageErreurs.setText("Nombre de lettres erronées :  " + jeu.getNbErreurs() + " / 6");

            if ((jeu.getNbMaxErreurs() - jeu.getNbErreurs()) <= 0) {
                chargementFin(false);
            }
        } else {
            for (int pos : positions) {
                affichageMot.setCharAt(pos * 2, lettreChoisie);
            }
            labelMot.setText(affichageMot.toString());

            if (nbTrouvees == 1) {
                commentaire.setText("Bien joué " + jeu.getNomJoueur() + "! Vous avez trouvé une lettre, tentez à nouveau !");
            } else {
                commentaire.setText("Wow " + jeu.getNomJoueur() + "! Cette lettre est présente plusieurs fois dans le mot !");
            }
            if (jeu.ToutTrouve()) {
                chargementFin(true);
            }
        }
    }

    private void chargementFin(boolean victoire) {
    	
    	PauseTransition pause = new PauseTransition(Duration.seconds(1));
        pause.setOnFinished(event -> Navigation.afficherFin(victoire));
        pause.play();
    }
    
}