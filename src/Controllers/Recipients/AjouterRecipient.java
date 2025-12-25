package Controllers.Recipients;
import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.*;
import Models.*;
import Models.SQLMethods;
import javafx.collections.*;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class AjouterRecipient implements Initializable{
	
	@FXML private BorderPane Content;
	
	@FXML private Button Annuler;
	@FXML private Button Ajouter; 
	@FXML private TextField recipient;
	@FXML private TextField description;
	@FXML private TextField couleur;
	@FXML private Label result;
	
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) { }
	
	@FXML public void Ajouter(final ActionEvent actionEvent) throws IOException { 
		if((recipient.getText()!="")&&(description.getText()!="")&&(couleur.getText()!="")) {
			boolean res_insertion=SQLMethods.RunSqlCom("INSERT INTO recipient(type,description,couleur) VALUES ('"
			+recipient.getText()+"','"+description.getText()+"','"+couleur.getText()+"')");
			if(res_insertion) { result.setText("Récipient bien ajouté.");}
			else { result.setText("Récipient n'est pas ajouté, Vérifier les informations entrées.");}
		}else { result.setText("Remplir les champs obligatoires."); }
	}
	
	@FXML public void Annuler(final ActionEvent actionEvent) throws IOException {
		Stage primaryStage=new Stage();
		Stage stage = (Stage) Annuler.getScene().getWindow();
	    stage.close();
	}
}