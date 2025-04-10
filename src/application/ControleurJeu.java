package application;
import java.io.IOException;
import java.util.Vector;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

public class ControleurJeu{
	@FXML
	private Label labelMot;
	
	@FXML
	private ImageView imagePendu;
	
	@FXML
	private Label commentaire;
	
	@FXML
	private Label affichageErreurs;
	
	
	private char lettreChoisie;
	private GestionJeu jeu; 
	private StringBuilder affichageMot;
	
	public ControleurJeu() {
		
	}
	
	@FXML
	private void initialize()throws IOException {
		jeu = new GestionJeu(Main.class.getResource("/ressources/dico.txt").getFile());
		jeu.InitialiserPartie();
		jeu.setNbMaxErreurs(6);
		
		commentaire.setText("Choisissez votre première lettre ! ");
		affichageErreurs.setText("Nombre de lettres erronées :  0 / 6");
		
		affichageMot = new StringBuilder();
		for (int i=0; i< jeu.getMotMystere().length(); i++ ) {
			affichageMot.append("_ ");
		}
		labelMot.setText(affichageMot.toString());	
	}
	
	@FXML
	public void ChoisirLettre(ActionEvent event) {
		Button b = (Button) event.getSource();
		lettreChoisie = b.getText().charAt(0);
		b.setVisible(false);
		jeu.MemoriserLettreChoisie(lettreChoisie);
		
		Vector<Integer> positions = new Vector<>();
		int nbTrouvees = jeu.ChercherLettreDansMot(lettreChoisie, positions);
		    
		if (nbTrouvees == 0) {
		    jeu.MAJNbErreurs();
		    commentaire.setText("Dommage ! La lettre n'est pas présente dans le mot ! Il vous reste " +( jeu.getNbMaxErreurs() - jeu.getNbErreurs())+ " erreurs... Essayez encore NOM !");
		    affichageErreurs.setText("Nombre de lettres erronées :  "+ jeu.getNbErreurs() + " / 6");
		    if (jeu.MaxErreursDepasse()) {
		    	JeuPerdu();
		    }
		}
		else {
			for (int pos : positions) {
				affichageMot.setCharAt(pos*2 , lettreChoisie);
			}
			labelMot.setText(affichageMot.toString());
			jeu.setNbLettresTrouvees(jeu.getNbLettresTrouvees() + nbTrouvees);
			
			if (nbTrouvees == 1) {
				commentaire.setText("Bien joué NOM! Vous avez trouvé une lettre, tente le coup à nouveau !");
			}
			else {
				commentaire.setText("Wow NOM, cette lettre est présente plusieurs fois dans le mot ! Allez, une autre lettre ! ");
			}
			if (jeu.ToutTrouve()) {
				JeuGagne();
			}
		}
	}
		

	private void JeuGagne() {
		// TODO Auto-generated method stub
		
	}

	private void JeuPerdu() {
		// TODO Auto-generated method stub
		
	}

	
}
