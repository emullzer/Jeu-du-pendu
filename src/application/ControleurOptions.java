package application;

import java.io.File;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class ControleurOptions {
	
	 @FXML
	    private RadioButton radioFenetre;

	    @FXML
	    private RadioButton radioPleinEcran;

	    @FXML
	    private Slider sliderTaillePolice;

	    @FXML
	    private Label labelExemple;

	    @FXML
	    private Button btnImporterFichier;

	    @FXML
	    private ListView<HBox> listChoix; 
	    private ToggleGroup resolution;

	    @FXML
	    public void initialize() {
	        // Groupe de boutons radio
	        resolution = new ToggleGroup();
	        radioFenetre.setToggleGroup(resolution);
	        radioPleinEcran.setToggleGroup(resolution);

	        // Slider : taille de la police
	        sliderTaillePolice.setMin(10);
	        sliderTaillePolice.setMax(40);
	        sliderTaillePolice.setValue(14); // valeur par défaut

	        labelExemple.setStyle("-fx-font-size: 14px");

	        sliderTaillePolice.valueProperty().addListener((obs, oldVal, newVal) -> {
	            int taille = newVal.intValue();
	            labelExemple.setStyle("-fx-font-size: " + taille + "px");
	        });

	        // Initialisation de la liste avec images + textes
	        ajouterChoixDansListe();
	    }

	    private void ajouterChoixDansListe() {
	        listChoix.getItems().clear();

	        HBox choix1 = creerItemAvecImageEtTexte("/ressources/images/pendu_6.png", "Classique");
	        HBox choix2 = creerItemAvecImageEtTexte("/ressources/images/tracteur_6.png", "Tracteur");

	        listChoix.getItems().addAll(choix1, choix2);
	    }

	    private HBox creerItemAvecImageEtTexte(String imagePath, String texte) {
	        ImageView imageView = new ImageView(new Image(getClass().getResourceAsStream(imagePath)));
	        imageView.setFitHeight(24);
	        imageView.setFitWidth(24);

	        Label label = new Label(texte);
	        label.setStyle("-fx-padding: 5px;");

	        HBox hbox = new HBox(10, imageView, label);
	        return hbox;
	    }

	    @FXML
	    public void handleImporterFichier() {
	        FileChooser fileChooser = new FileChooser();
	        fileChooser.setTitle("Importer un fichier");

	        File fichier = fileChooser.showOpenDialog(new Stage());
	        if (fichier != null) {
	            System.out.println("Fichier sélectionné : " + fichier.getAbsolutePath());
	            
	        }
	    }
}
