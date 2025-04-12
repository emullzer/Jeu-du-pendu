package application;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ControleurFin {

    @FXML
    private Label mot;

    private String texteMot;

    public ControleurFin() {
    }

    public void setMot(String cf) {
        this.texteMot = cf;
        if (mot != null) {
            mot.setText(texteMot);
        }
    }

    @FXML
    private void initialize() {
        if (texteMot != null) {
            mot.setText(texteMot);
        }
    }
    
}

