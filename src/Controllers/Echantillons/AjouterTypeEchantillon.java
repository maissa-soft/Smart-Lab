package Controllers.Echantillons;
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

public class AjouterTypeEchantillon implements Initializable{
	
	@FXML private BorderPane Content;
	
	@FXML private Button Annuler;
	@FXML private Button Ajouter; 
	@FXML private TextField typeEchantillon;
	@FXML private TextField descriptionEchantillon;
	@FXML private TextField volumeMin;
	@FXML private ComboBox<String> unite;
	@FXML private ComboBox<String> recipient;
	@FXML private Label result;
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) { 
		//Content.isResizable();
		ObservableList<String> data=FXCollections.observableArrayList();   
		data.addAll("recipient 1","recipient 2");
		recipient.setItems(data);
		
		ObservableList<String> unites=FXCollections.observableArrayList();  
		ResultSet res=SQLMethods.select("SELECT * FROM unite");
		unites.add("Ajouter une nouvelle unité");
		try { while (res.next()) { unites.add(res.getString(2));} } 
		catch (SQLException e) { e.printStackTrace();}
		unite.setItems(unites);
	}
	
	
	@FXML public void Ajouter(final ActionEvent actionEvent) throws IOException { 
		if((unite.getValue()!="Choisir l'unité de mesure")&&(typeEchantillon.getText()!="")
				&&(recipient.getValue()!="Choisir le type de récipient")
				&&(descriptionEchantillon.getText()!="")&&(volumeMin.getText()!="")) {
			int id_unit=0;
			ResultSet res=SQLMethods.select("SELECT * FROM unite WHERE libelle='"+unite.getValue()+"'");
			try { while (res.next()) { id_unit=res.getInt(1);} } 
			catch (SQLException e) { e.printStackTrace();}
			
			boolean res_insertion=SQLMethods.RunSqlCom("INSERT INTO typeechantillon(nom,description,unite,vol_min) VALUES ('"
			+typeEchantillon.getText()+"','"+descriptionEchantillon.getText()+"',"+id_unit+","+volumeMin.getText()+")");
			if(res_insertion) {
				result.setText("Type échantillon bien ajouté.");
			}else { result.setText(result.getText()+" Type échantillon n'est pas ajouté, Vérifier les informations entrées.");}
			
		}else {
			result.setText("Remplir les champs obligatoires.");
		}
	}
	@FXML public void Annuler(final ActionEvent actionEvent) throws IOException {
		Stage primaryStage=new Stage();
		Stage stage = (Stage) Annuler.getScene().getWindow();
	    stage.close();
	}
}