package application;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DialogPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class ControleurBO {

	
    @FXML
    private Button rejouerButton;

    @FXML
    private Button parametresButton;

    @FXML
    private Button aideButton;

    @FXML
    private Button quitterButton;
    
    private GestionOptions gestionOp = new GestionOptions();

    @FXML
    private void initialize() {
        rejouerButton.setOnAction(event -> chargerScene("/ressources/jeu.fxml"));
        parametresButton.setOnAction(event -> { 
        	Stage stage = (Stage) rejouerButton.getScene().getWindow();
        	ouvrirBoiteOptions(stage);
        });
        aideButton.setOnAction(event -> {
            Alert dialogA = new Alert(Alert.AlertType.INFORMATION);
            dialogA.setTitle("Aide");
            dialogA.getButtonTypes().setAll(ButtonType.CLOSE);
            dialogA.setHeaderText("AIDE");
            String texte = "Vous pouvez, dans les options, changer plusieurs paramètres si vous trouvez le jeu trop dur ou trop simple.\n"
                    + "Vous pouvez utiliser votre propre dictionnaire. Pour cela, vous devez fournir un fichier .txt avec les mots choisis, séparés par un espace."
            		+ "Nous contacter : +33770063685 / par e-mail : jeupendu@gmail.com";
            dialogA.setContentText(texte);
            dialogA.showAndWait();
        });
        quitterButton.setOnAction(event -> quitterApplication());
    }

    private void chargerScene(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Scene scene = new Scene(loader.load());
            
            Stage stage = (Stage) rejouerButton.getScene().getWindow();
            stage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Erreur lors du chargement de " + fxml);
        }
    }

    private void quitterApplication() {
        Stage stage = (Stage) rejouerButton.getScene().getWindow();
        stage.close();
    }
    
    public void ouvrirBoiteOptions(Stage stage) {
        try {
        	gestionOp.setStage(stage);        	
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ressources/options.fxml"));
            loader.setController(new ControleurOptions(gestionOp));

            Parent root = loader.load();

            Stage dialogStage = new Stage();
            dialogStage.setTitle("Options");
            dialogStage.initOwner(stage);             
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.setResizable(false);   
            dialogStage.setScene(new Scene(root));

            dialogStage.showAndWait(); 
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    }