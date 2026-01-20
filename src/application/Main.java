package application;
	
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;

/**
 * Classe principale pour lancer l'application
 */
public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {
			// Chargement de la vue FXML mise à jour
			Parent root = FXMLLoader.load(getClass().getResource("interface.fxml"));
			Scene scene = new Scene(root);
			primaryStage.setScene(scene);
			primaryStage.setTitle("Système de Gestion des Employés - OCP");
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}