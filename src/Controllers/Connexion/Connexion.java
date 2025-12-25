package Controllers.Connexion;
import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import Models.*;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

//programmateur Sekhri Roumeissa ^-^ tel: 0657693945
public class Connexion implements Initializable{
	
	@FXML TextField email;
	@FXML PasswordField password;
	@FXML Label result;
	@FXML Button connexion;
	public static Employe userAuth;
	
	@Override public void initialize(URL arg0, ResourceBundle arg1) { }

	@FXML public void Connexion(final ActionEvent actionEvent) throws IOException { 
		if((email.getText()!="")&&(password.getText()!="")) {
			ResultSet user=SQLMethods.select("SELECT * FROM employe WHERE email='"+email.getText()+"'");
			try { 
				int i=0;
				while (user.next()) { 
					i++;
					String pass=user.getString(8);
					if(pass.equals(password.getText())) {
						userAuth=new Employe(user.getInt(1),user.getString(2),user.getString(3),user.getString(4),
								user.getString(5),user.getString(6),user.getString(7),pass,user.getString(9),user.getString(10));
						Stage connexionStage = (Stage) connexion.getScene().getWindow();
						connexionStage.close();
	
						Parent root = FXMLLoader.load(getClass().getResource("/Interfaces/Accueil.fxml"));
						Scene scene=new Scene(root);
						Stage primaryStage=new Stage();
						primaryStage.setScene(scene);
						primaryStage.centerOnScreen();
						primaryStage.setTitle("Smart-Lab");
						primaryStage.setMaximized(true);
						primaryStage.show();
					}else { result.setText("Mot de passe incorrecte"); result.setTextFill(Color.RED); }
				} 
				if(i==0) { result.setText("Aucun employé avec ces cordonées."); result.setTextFill(Color.RED); }
			}catch (SQLException e) { e.printStackTrace();}		
		}else { result.setText("Remplir les champs obligatoires"); result.setTextFill(Color.RED); }
    }	
	
	@FXML public void passwordOublie(final ActionEvent actionEvent) throws IOException { }
}