package application;
	
import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;


public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		Parent root;
		try {
			/*root = FXMLLoader.load(getClass().getResource("/Interfaces/Accueil.fxml"));
			Scene scene=new Scene(root);
			//scene.setFill(Color.TRANSPARENT);
			primaryStage.setScene(scene);
			//primaryStage.initStyle(StageStyle.TRANSPARENT);
			primaryStage.centerOnScreen();
			primaryStage.setTitle("Smart-Lab");
			primaryStage.setMaximized(true);
			primaryStage.show();*/
			root = FXMLLoader.load(getClass().getResource("/Interfaces/Connexion.fxml"));
			Scene scene = new Scene(root,600,280);
			primaryStage.setScene(scene);
			primaryStage.centerOnScreen();
			primaryStage.resizableProperty().setValue(false);
			primaryStage.setTitle("Connexion à Smart-Lab");
			primaryStage.show();
		} catch (IOException e) {e.printStackTrace();}
	}
	
	public static void main(String[] args) { launch(args); }
}