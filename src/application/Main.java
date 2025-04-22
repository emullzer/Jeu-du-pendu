package application;
	
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;



public class Main extends Application {
	
	
	@Override
	public void start(Stage primaryStage) {
		try {
			GestionJeu jeu = new GestionJeu(Main.class.getResource("/ressources/dico.txt").getFile());
			GestionOptions options = new GestionOptions();
			
			Navigation.setPrimaryStage(primaryStage);
			Navigation.setGestionOptions(options);
			Navigation.setGestionJeu(jeu);
			
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/ressources/intro.fxml"));
			
			loader.setController(new ControleurIntro(jeu));
			BorderPane root = loader.load();
			
			Scene scene = new Scene(root,650,450);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			
			primaryStage.setScene(scene);
			primaryStage.show();
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
