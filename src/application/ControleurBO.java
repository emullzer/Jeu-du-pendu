package application;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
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
        rejouerButton.setOnAction(event -> chargerScene("/ressources/jeu.fxml"));
        parametresButton.setOnAction(event -> chargerScene("/ressources/parametres.fxml"));
        // aideButton.setOnAction(event -> chargerScene("/ressources/aide.fxml")); pas fxml mais page d'alert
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
    }