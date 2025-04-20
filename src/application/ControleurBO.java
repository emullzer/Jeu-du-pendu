package application;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DialogPane;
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
    }