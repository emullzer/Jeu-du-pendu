package application;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

public class ControleurFin {

    @FXML
    private Label mot;
    
    @FXML
    private Label label;
    
    @FXML
    private Label labelBanderole;
    
    @FXML
    private ImageView banderole;
    
    @FXML
    private ImageView dino;
    
    @FXML
    private ImageView perso;

 // private GestionOptions options; s'il on voulait comme champ options on pourrait le passer par le constructeur de la classe (comme pour jeu) cela permettrait d'effectuer les changements des options sur la page fin(ex taille caractère,...


    public ControleurFin() {
    }

    
    @FXML
    private void initialize() {
    }
    
    public void setMot(String s ) {
        if (s != null) {
            mot.setText(s);
        }
    }
    
    public void setFin(boolean victoire, String nom) {
    	if (victoire == true) { victoire(nom);}
    	else { defaite();}
    }


	private void defaite() {
		banderole.setImage(new Image(getClass().getResource("/ressources/images/image_perdu1.png").toString()));
		labelBanderole.setText("Dommage...Tu feras mieux la prochaine fois !");
		labelBanderole.setPrefWidth(300);
		StackPane.setMargin(labelBanderole,new Insets(-7,0,0,0));
		
		label.setText("Le mot mystère à trouver était :");
		perso.setImage(new Image(getClass().getResource("/ressources/images/image_perdu2.png").toString()));
	}


	private void victoire(String nom) {
		banderole.setImage(new Image(getClass().getResource("/ressources/images/image_gagne2.png").toString()));
		labelBanderole.setText("Félicitations " + nom + "!");
		labelBanderole.setPrefWidth(207);
		StackPane.setMargin(labelBanderole,new Insets(-22,0,0,0));
		
		label.setText("Vous avez trouvé le mot mystère :");
		perso.setImage(new Image(getClass().getResource("/ressources/images/image_gagne1.png").toString()));
		dino.setImage(new Image(getClass().getResource("/ressources/images/image_gagne3.gif").toString()));
	}
}

