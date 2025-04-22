package application;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Navigation {
	private static Stage stage;
	private static GestionOptions options;
	private static GestionJeu jeu;
	
	
	public static void setPrimaryStage(Stage st) {
		stage = st;
	}
	
	public static void setGestionOptions(GestionOptions gestOp) {
		options = gestOp;
	}
	
	public static void setGestionJeu(GestionJeu gestJeu) {
		jeu = gestJeu;
	}
	
	
	public static void afficherJeu() {
		try {
			FXMLLoader loader = new FXMLLoader(Navigation.class.getResource("/ressources/jeu.fxml"));
			
			ControleurJeu cj = new ControleurJeu(jeu,options);
			loader.setController(cj);
        	Parent root = loader.load();
        	
            //cj.setNom(jeu.getNomJoueur());
        	
            stage.setScene(new Scene(root,650,450));
            stage.setFullScreen(options.isPleinEcran());
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void afficherFin(boolean victoire) {
		try {
		FXMLLoader loader = new FXMLLoader(Navigation.class.getResource("/ressources/fin.fxml"));
		BorderPane root = loader.load();
        
        String mot = jeu.getMotMystere();
        
        ControleurFin cf = loader.getController();
        cf.setMot(mot);
        cf.setFin(victoire,jeu.getNomJoueur());
       
        stage.setScene(new Scene(root,650,450));
        stage.setFullScreen(options.isPleinEcran());
    } catch (IOException e) {
        e.printStackTrace();
    	}
	}
	
	
	public static void afficherOptions() {
		try {  
			
            FXMLLoader loader = new FXMLLoader(Navigation.class.getResource("/ressources/options.fxml"));
            ControleurOptions co = new ControleurOptions(options);
            loader.setController(co);
            
            DialogPane pane = loader.load();
            
            Dialog<GestionOptions> dialog = new Dialog<>();
            dialog.setTitle("Options");
            dialog.setDialogPane(pane);
            
            ButtonType applyType  = ButtonType.APPLY;   
            ButtonType finishType = ButtonType.FINISH;  
            ButtonType cancelType = new ButtonType("Annuler", ButtonData.CANCEL_CLOSE);
            ButtonType resetType=new ButtonType("Réinitialiser");
            
            pane.getButtonTypes().setAll(finishType,applyType,cancelType,resetType);
            
            
            Button btnApply  = (Button) pane.lookupButton(applyType);
            
            btnApply.addEventFilter(ActionEvent.ACTION, ev -> {
                GestionOptions modif = co.getOptionsModifiees();
                setGestionOptions(modif);
                ev.consume();
            });
            
            Button btnReset=(Button) pane.lookupButton(resetType);
            
            btnReset.addEventFilter(ActionEvent.ACTION,ev ->{
            	co.reinitialiser();
            	ev.consume();
            });
            
            Button cancelButtonNode = (Button) pane.lookupButton(cancelType);
            cancelButtonNode.setVisible(false);
            cancelButtonNode.setManaged(false);
            
            stage.setFullScreen(options.isPleinEcran());
            dialog.showAndWait();

        } catch (IOException e) {
            e.printStackTrace();
        }
	}
	
	public static void afficherAide() {
		Alert dialogA = new Alert(Alert.AlertType.INFORMATION);
        dialogA.setTitle("Aide");
        dialogA.getButtonTypes().setAll(ButtonType.CLOSE);
        dialogA.setHeaderText("AIDE");
        dialogA.getDialogPane().setPrefSize(400,300);
        
        String texte = "But du Jeu :  Lettre par lettre, trouvez le mot mystère !\n \n"
                + "Règles du jeu :  Cliquez avec votre souris parmi les lettres proposées. Si la lettre choisie est présente une ou plusieurs fois dans le mot mystère alors elle est ajoutée au mot à trou. Mais si la lettre n'est pas présente dans le mot on ajoute une nouvelle partie au pendu\r\n"
                + "Attention ! Si le pendu est entièrement complété,  Vous avez perdu ! \n \n"
        		+ "Nous contacter : +33 7 70 06 36 85 / par e-mail : jeupendu@gmail.com";
        
        dialogA.setContentText(texte);
        dialogA.showAndWait();
	}
}
