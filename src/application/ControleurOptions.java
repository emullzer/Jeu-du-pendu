package application;

import java.io.File;

import application.GestionOptions.Potence;
import javafx.fxml.FXML;
import javafx.scene.Node;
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
	    private Button importButton;

	    @FXML
	    private ListView<HBox> listChoix; 
	    
	    @FXML
	    private ToggleGroup resolution;
	    
	    
	    
	    private boolean ecran;
	    private Potence potence;
	    private String cheminDico;
	    
	    private final GestionOptions gestion;

	    public ControleurOptions(GestionOptions gestion) {
	        this.gestion = gestion;
	    }

	    @FXML
	    public void initialize() {
	    	ecran = gestion.isPleinEcran();
	    	potence = gestion.getPotence();
	    	cheminDico = gestion.getDico();
	        
	    	if (ecran) {
	    	    radioPleinEcran.setSelected(true);
	    	} else {
	    	    radioFenetre.setSelected(true);
	    	}
	        resolution = new ToggleGroup();
	        radioFenetre.setToggleGroup(resolution);
	        radioPleinEcran.setToggleGroup(resolution);
	        resolution.selectedToggleProperty().addListener((obs, bouton1, bouton2) -> {
	        	ecran = modeFenetre((RadioButton)bouton2);
	        });
	   
	        sliderTaillePolice.setMin(10);
	        sliderTaillePolice.setMax(60);
	        sliderTaillePolice.setValue(gestion.getTaillePolice()); 

	        labelExemple.setStyle("-fx-font-size: " + gestion.getTaillePolice() + "px;");

	        sliderTaillePolice.valueProperty().addListener((obs, Val, Val2) -> {
	            gestion.setTaillePolice(Val2.doubleValue());
	            labelExemple.setStyle("-fx-font-size: " + Val2 + "px;");
	        });
	        
	        listChoix.getItems().clear();

	        HBox pendu = creerItem("/ressources/images/pendu_6.png", "Classique");
	        HBox tracteur = creerItem("/ressources/images/tracteur_6.png", "Tracteur");

	        listChoix.getItems().addAll(pendu,tracteur);
	        
	        if (potence.toString().equals("pendu")) {
	        	listChoix.getSelectionModel().select(pendu);
	    	} else {
	    		listChoix.getSelectionModel().select(tracteur);
	    	}
	        
	        listChoix.getSelectionModel().selectedItemProperty().addListener((obs, Val1, Val2) -> {
	            if (Val2 != null) {
	            	Node node = Val2.getChildren().get(1);
	            	String nomPotence = ((Label)node).getText();
	            	
	            	if (nomPotence.equals("Classique")){potence = Potence.PENDU ;}
	            	else {potence = Potence.TRACTEUR; }
	            }
	        });
	    }

	    private HBox creerItem(String chemin, String texte) {
	        ImageView imageView = new ImageView(new Image(getClass().getResourceAsStream(chemin)));
	        imageView.setFitHeight(24);
	        imageView.setFitWidth(24);

	        Label label = new Label(texte);
	        label.setStyle("-fx-padding: 5px;");

	        HBox hbox = new HBox(10, imageView, label);
	        return hbox;
	    }
	    
	    @FXML
	    private void importerFichier() {
	    	FileChooser fileChooser = new FileChooser();
	        fileChooser.setTitle("Choisir un dictionnaire (.txt)");
	        
	        fileChooser.getExtensionFilters().add(
	            new FileChooser.ExtensionFilter("Fichiers texte", "*.txt")
	        );
	        
	        Stage stage = (Stage) importButton.getScene().getWindow();
	        File fichier = fileChooser.showOpenDialog(stage);

	        if (fichier != null) {
	            cheminDico = fichier.getAbsolutePath(); 
	          
	            
	        }
	    }
	    
	    private boolean modeFenetre(RadioButton r) {
	    	String mode = r.getText();
	    	System.out.println(mode);
	    	if (r == radioFenetre) {return false;}
	    	else { 
	    		return true;
	    	}
	    }
	    
	    public GestionOptions getOptionsModifiees(){
	    	gestion.setPleinEcran(ecran);
	    	gestion.setTaillePolice(sliderTaillePolice.getValue());
	    	gestion.setDico(cheminDico);
	    	gestion.setPotence(potence);
	  
	    	return gestion;
	    }
	    public void reinitialiser() {
	    	gestion.setTaillePolice(14);
	    	gestion.setDico("src/ressources/dico.txt");
	    	gestion.setPotence(Potence.PENDU);
	    	gestion.setPleinEcran(false);
	    	
	    	radioFenetre.setSelected(true);
	    	listChoix.getSelectionModel().select(0);
	    	sliderTaillePolice.setValue(14);   	
	    	
	    	
	    	
	    }
}
