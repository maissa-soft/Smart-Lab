package Controllers.Tests;

import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

import Models.Employe;
import Models.Patient;
import Models.SQLMethods;
import javafx.beans.InvalidationListener;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class AjourterUniteDeMesure implements Initializable{
	
	@FXML private Button Annuler;
	@FXML private Button Ajouter; 
	@FXML private TextField unite;
	@FXML private Label result;
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) { }
	
	
	@FXML public void Ajouter(final ActionEvent actionEvent) throws IOException { 
		result.setText("");
		if(unite.getText()!="") {
			boolean res_insertion=SQLMethods.RunSqlCom("INSERT INTO unite(libelle) VALUES ('"+unite.getText()+"')");
			if(res_insertion) {
				result.setText(result.getText()+" Unité de mesure bien ajouté.");
			}else { result.setText(result.getText()+" Unité n'est pas ajouté, Vérifier les informations entrées.");}
		}else {
			result.setText("L'unité ne doit etre pas null");
		}
	}
	@FXML public void Annuler(final ActionEvent actionEvent) throws IOException { 
		Stage primaryStage=new Stage();
		Stage stage = (Stage) Annuler.getScene().getWindow();
	    stage.close();
	}
}