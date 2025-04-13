package application;

import java.io.IOException;
import java.util.Vector;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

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

    private GestionJeu jeu;
    private StringBuilder affichageMot;
    private String nom; 

    public ControleurJeu() {
    }

    @FXML
    private void initialize() throws IOException {
        jeu = new GestionJeu(Main.class.getResource("/ressources/dico.txt").getFile());
        jeu.InitialiserPartie();
        jeu.setNbMaxErreurs(6);
        jeu.setMotMystere(jeu.getMotMystere().toUpperCase());

        Image image = new Image(getClass().getResource("/ressources/images/pendu_0.png").toString());
        imagePendu.setImage(image);
        commentaire.setText("Choisissez votre première lettre !");
        affichageErreurs.setText("Nombre de lettres erronées :  0 / 6");

        affichageMot = new StringBuilder();
        for (int i = 0; i < jeu.getMotMystere().length(); i++) {
            affichageMot.append("_ ");
        }
        labelMot.setText(affichageMot.toString());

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

            Image image = new Image(getClass().getResource("/ressources/images/pendu_" + jeu.getNbErreurs() + ".png").toString());
            imagePendu.setImage(image);
            commentaire.setText("Dommage, " + nom + "! La lettre n'est pas présente dans le mot ! Il vous reste "
                    + (jeu.getNbMaxErreurs() - jeu.getNbErreurs()) + " erreurs... Essayez encore !");
            affichageErreurs.setText("Nombre de lettres erronées :  " + jeu.getNbErreurs() + " / 6");

            if ((jeu.getNbMaxErreurs() - jeu.getNbErreurs()) <= 0) {
                JeuDefaite();
            }
        } else {
            for (int pos : positions) {
                affichageMot.setCharAt(pos * 2, lettreChoisie);
            }
            labelMot.setText(affichageMot.toString());

            if (nbTrouvees == 1) {
                commentaire.setText("Bien joué, " + nom + "! Vous avez trouvé une lettre, tentez à nouveau !");
            } else {
                commentaire.setText("Bravo, " + nom + "! Cette lettre est présente plusieurs fois dans le mot !");
            }
            if (jeu.ToutTrouve()) {
                JeuVictoire();
            }
        }
    }

    private void JeuVictoire() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ressources/victoire.fxml"));
        BorderPane root;
        try {
            root = loader.load();
            Stage stage = (Stage) labelMot.getScene().getWindow();
            stage.setScene(new Scene(root));

        } catch (IOException e) {
            e.printStackTrace();
            commentaire.setText("Erreur lors du chargement de la page de victoire.");
        }
    }

    private void JeuDefaite() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ressources/defaite.fxml"));
        BorderPane root;
        try {
            root = loader.load();
            Stage stage = (Stage) labelMot.getScene().getWindow();
            String mot = jeu.getMotMystere();
            ControleurFin cf = loader.getController();
            cf.setMot(mot);
            stage.setScene(new Scene(root));

        } catch (IOException e) {
            e.printStackTrace();
            commentaire.setText("Erreur lors du chargement de la page de défaite.");
        }
    }

    public void setNom(String nom2) {
        if(nom2==null) {
        	nom="";
        }
        else {nom=nom2;}
    }
}