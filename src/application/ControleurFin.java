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

        mot.setText(cf);

    }

    @FXML
    private void initialize() {
     mot.setText(texteMot);
    }
}

