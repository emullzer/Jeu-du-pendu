package application;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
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
    

    @FXML
    private void initialize() {
        rejouerButton.setOnAction(event -> Navigation.afficherJeu());
        
        parametresButton.setOnAction(event -> Navigation.afficherOptions());
        
        aideButton.setOnAction(event -> Navigation.afficherAide());
        
        quitterButton.setOnAction(event -> quitterApplication());
    }

    private void quitterApplication() {
        Stage stage = (Stage) rejouerButton.getScene().getWindow();
        stage.close();
    }
    
   }