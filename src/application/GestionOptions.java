 package application;

import java.io.File;

import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class GestionOptions {


    private double taillePolice = 14;
    private String dico = "dico.txt";
    private String potence = "pendu";
    private String mode = "Fenêtré";

    public void setTaillePolice(double taille) {
        this.taillePolice = taille;
        System.out.println("Taille enregistrée : " + taille);
    }

    public double getTaillePolice() {
        return taillePolice;
    }
    
    public void setDico(String dico)
    {
    	this.dico = dico;
    }
    
    public String getDico()
    {
    	return this.dico;
    }

    public void setPotence(String p)
    {
    	this.potence = p;
    }
    
    public String getPotence()
    {
    	return this.potence;
    }
    
    
    public void choisirFichier() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Importer un fichier");

        File fichier = fileChooser.showOpenDialog(new Stage());
        if (fichier != null) {
            System.out.println("Fichier sélectionné : " + fichier.getAbsolutePath());
        }
    }
    
    public String getMode()
    {
    	return mode;
    }
    
    public void setMode(Stage stage, String mode)
    {
    	if(mode == "Fenêtré")
    	{
    		stage.setFullScreen(true);
    	}
    	else {
    		stage.setFullScreen(false);
    	}
    }
       
    
}
