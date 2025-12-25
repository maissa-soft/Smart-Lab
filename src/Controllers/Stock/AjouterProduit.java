package Controllers.Stock;

import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

import Models.Employe;
import Models.Patient;
import Models.Produit;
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

public class AjouterProduit implements Initializable{
	
	@FXML private BorderPane Content;
	
	@FXML private Button Annuler,Ajouter;
	@FXML private TextField nom,type,quantMin,quantAchat,prix;
	@FXML private Label result,labelType;
	@FXML private DatePicker dateExp,dateEntre;
	
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) { 	}
	
	
	@FXML 
	public void Ajouter(final ActionEvent actionEvent) throws IOException { 
		result.setText("");
		/*if((nom.getText()!="")&&(prix.getText()!="")&&(type.getText()!="")&&(quantMin.getText()!="")) {
			boolean res_insertion=false;
			if(dateExp.getValue()==null) {
				res_insertion=SQLMethods.RunSqlCom("INSERT INTO produit(nom,type,category,quantMin,quantStock,prix)"
						+ "VALUES ('"+nom.getText()+"','"+type.getText()+"','"+labelType.getText()+"',"+quantMin.getText()+","
						+quantAchat.getText()+","+prix.getText()+")");
			}else {
				res_insertion=SQLMethods.RunSqlCom("INSERT INTO produit(nom,type,category,quantMin,quantStock,prix,dateExp)"
						+ "VALUES ('"+nom.getText()+"','"+type.getText()+"','"+labelType.getText()+"',"+quantMin.getText()+","
						+quantAchat.getText()+","+prix.getText()+",'"+dateExp.getValue()+"')");
			}
			if(res_insertion) {
				result.setText("Produit "+labelType.getText()+" bien ajouté.");
			}else { result.setText("Produit n'est pas ajouté, Vérifier les informations entrées.");}
		}else { result.setText("Vous devez remplir les champs obligatoires"); }*/
		
		if((nom.getText()!="")&&(prix.getText()!="")&&(type.getText()!="")&&(quantMin.getText()!="")&&(dateEntre.getValue()!=null)) {
			boolean res_insertion=false,res_insertionD=false;
			
			res_insertion=SQLMethods.RunSqlCom("INSERT INTO produit(nom,type,category,quantMin,quantStock,prix)"
					+ " VALUES ('"+nom.getText()+"','"+type.getText()+"','"+labelType.getText()+"',"+quantMin.getText()+","
					+quantAchat.getText()+","+prix.getText()+")");
	
			if(res_insertion) {
				ResultSet produit=SQLMethods.select("SELECT * FROM produit WHERE nom='"+nom.getText()+"' and type='"+type.getText()+"'"
						+ " and category='"+labelType.getText()+"' and quantMin="+quantMin.getText()+" and prix="+prix.getText());
				int idp=0;
				try {while (produit.next()) { idp=produit.getInt(1);}}
				catch (SQLException e) { e.printStackTrace();}
				
				if(idp!=0) {
					if(dateExp.getValue()==null) {
						res_insertionD=SQLMethods.RunSqlCom("INSERT INTO produitentre(id_produit,dateEntree,quantity) VALUES "
								+ "("+idp+",'"+dateEntre.getValue()+"',"+quantAchat.getText()+")");
					}else {
						res_insertionD=SQLMethods.RunSqlCom("INSERT INTO produitentre(id_produit,dateEntree,quantity,dateExp) VALUES "
								+ "("+idp+",'"+dateEntre.getValue()+"',"+quantAchat.getText()+",'"+dateExp.getValue()+"')");
					}
				}else {result.setText("Produit ajouté mais la quantité entré n'est pas ajouté.");}
			}else { result.setText("Produit n'est pas ajouté, Vérifier les informations entrées.");}

		    if(res_insertionD) {
				result.setText("Produit "+labelType.getText()+" bien ajouté.");
			}else { result.setText("Produit n'est pas ajouté, Vérifier les informations entrées.");}
		}else { result.setText("Vous devez remplir les champs obligatoires"); }
	}

	@FXML 
	public void Annuler(final ActionEvent actionEvent) throws IOException {
		Stage primaryStage = new Stage();
		Stage stage = (Stage) Annuler.getScene().getWindow();
	    stage.close();
	}
}