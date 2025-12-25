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

public class AjouterTest implements Initializable{
	
	@FXML private BorderPane Content;
	
	@FXML private Button Annuler,Ajouter; 
	@FXML private TextField test,alias,sousCatégorie,TempsMin,TempsMax;
	@FXML private ComboBox<String> unite;
	@FXML private TextField min,max,prix;
	@FXML private ComboBox<String> recipient,echantillon,listeCategorie;
	@FXML private Label result;
	
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) { 
		
		//Récupérer les récipients
		ObservableList<String> recipients=FXCollections.observableArrayList();   
		ResultSet res1=SQLMethods.select("SELECT * FROM recipient");
		try { while (res1.next()) { recipients.add(res1.getInt(1)+": "+res1.getString(2)+" "+res1.getString(4));} } 
		catch (SQLException e) { e.printStackTrace();}
		recipient.setItems(recipients);
		
		//Récupérer les unitées
		ObservableList<String> unites=FXCollections.observableArrayList();  
		ResultSet res2=SQLMethods.select("SELECT * FROM unite");
		try { while (res2.next()) { unites.add(res2.getString(2));} } 
		catch (SQLException e) { e.printStackTrace();}
		unite.setItems(unites);
		
		//Récupérer les unitées
		ObservableList<String> echantillons=FXCollections.observableArrayList();  
		ResultSet res3=SQLMethods.select("SELECT * FROM typeechantillon");
		try { while (res3.next()) { echantillons.add(res3.getInt(1)+":"+res3.getString(2)+" "+res3.getString(3));} } 
		catch (SQLException e) { e.printStackTrace();}
		echantillon.setItems(echantillons);
		
		ObservableList<String> l=FXCollections.observableArrayList();   
	    ResultSet r=SQLMethods.select("SELECT * FROM categorie");
		try { 
			while (r.next()) {l.add(r.getString(2));} 
		}catch (SQLException e) { e.printStackTrace();}
		listeCategorie.setItems(l); 
	}
	
	
	@FXML 
	public void Ajouter(final ActionEvent actionEvent) throws IOException { 	
		if((unite.getValue()!="Choisir l'unité de mesure")&&(test.getText()!="")&&(recipient.getValue()!="Choisir le type de récipient")
				&&(prix.getText()!="")&&(alias.getText()!="")&&(!(listeCategorie.getValue()).equals("Sélectionner la catégorie"))) {
			int id_unit=UniteId(),id_cat=CategoryId();
			String idRecipient=RecipientId(),idTypeEchantillon=TypeEchantillonId(),valRef=null;
					
			if((max.getText()=="")&&(min.getText()=="")) {result.setText("Remplir les champs obligatoires."); }
			else {
				if((max.getText()!="")&&(min.getText()!="")) { insertMinAndMax(valRef,id_cat,id_unit,idRecipient,idTypeEchantillon); }
				else {
					if ((max.getText()!="")) { insertMax(valRef,id_cat,id_unit,idRecipient,idTypeEchantillon); }
					else{ insertMin(valRef,id_cat,id_unit,idRecipient,idTypeEchantillon); }
				}
			}			
		}else { result.setText("Remplir les champs obligatoires."); }
	}
	
	public int UniteId() {
		int id_unit=0;
		ResultSet res=SQLMethods.select("SELECT * FROM unite WHERE libelle='"+unite.getValue()+"'");
		try { while (res.next()) { id_unit=res.getInt(1);} } 
		catch (SQLException e) {id_unit=0;}
		return id_unit;
	}
	
	public String RecipientId() {
		final String SEPARATEUR = ":"; String conte =recipient.getValue();
        String mots[] = conte.split(SEPARATEUR); 
        String idRecipient=(mots[0]);
		return idRecipient;
	}
	
	public String TypeEchantillonId() {
		final String SEPARATEUR = ":"; 
		String conte =echantillon.getValue(); 
		String motsE[] = conte.split(SEPARATEUR); 
		String idTypeEchantillon=(motsE[0]);       
		return idTypeEchantillon;
	}
	
	public int CategoryId() {
		int id_cat=0;
		ResultSet res1=SQLMethods.select("SELECT * FROM categorie WHERE nomCategorie='"+listeCategorie.getValue()+"'");
		try { while (res1.next()) { id_cat=res1.getInt(1);} } 
		catch (SQLException e) { e.printStackTrace();}
		return id_cat;
	}
	
	public void insertMinAndMax(String valRef,int id_cat,int id_unit,String idRecipient,String idTypeEchantillon){
		valRef="[ "+min.getText()+" - "+max.getText()+" ]";
		boolean res_insertion;
		if(sousCatégorie.getText()=="") {
			res_insertion=SQLMethods.RunSqlCom("INSERT INTO test (test,alias,catégorie,unite,min,max,prix,"
					+ "type_recipient,type_echantillon,valeur_references,TempsMin,TempsMax) VALUES ('"+test.getText()+ "','"
					+ alias.getText()+"',"+id_cat+","+id_unit+","+min.getText()+","+max.getText()
					+ ","+prix.getText()+","+idRecipient+","+idTypeEchantillon+",'"+valRef+"',"+TempsMin.getText()+","+TempsMax.getText()+")");
		}else {
			res_insertion=SQLMethods.RunSqlCom("INSERT INTO test (test,alias,catégorie,sousCatégorie,unite,min,max,prix,"
					+ "type_recipient,type_echantillon,valeur_references,TempsMin,TempsMax) VALUES ('"+test.getText()+ "','"
					+ alias.getText()+"',"+id_cat+",'"+sousCatégorie.getText()+ "',"+id_unit+","+min.getText()+","+max.getText()
					+ ","+prix.getText()+","+idRecipient+","+idTypeEchantillon+",'"+valRef+"',"+TempsMin.getText()+","+TempsMax.getText()+")");
		}
		if(res_insertion) {
			Alert a=new Alert(Alert.AlertType.INFORMATION);
	        a.setContentText(" Test bien ajouté."); a.show();
			Stage primaryStage=new Stage();
			Stage stage = (Stage) Ajouter.getScene().getWindow();
		    stage.close();
		}else { result.setText("Test n'est pas ajouté, Vérifier les informations entrées.");}
	}
	
	public void insertMax(String valRef,int id_cat,int id_unit,String idRecipient,String idTypeEchantillon){
		valRef="<= "+max.getText();
		boolean res_insertion=SQLMethods.RunSqlCom("INSERT INTO test (test,alias,catégorie,sousCatégorie,unite,max,prix,"
				+ "type_recipient,type_echantillon,valeur_references,TempsMin,TempsMax) VALUES ('"+test.getText()+ "','"
				+alias.getText()+"',"+id_cat+",'"+sousCatégorie.getText()+ "',"+id_unit+","+max.getText()+","+prix.getText()
				+","+idRecipient+","+idTypeEchantillon+",'"+valRef+"',"+TempsMin.getText()+","+TempsMax.getText()+")");
		if(res_insertion) {
			//result.setText(" Test bien ajouté.");
			Alert a=new Alert(Alert.AlertType.INFORMATION);
	        a.setContentText(" Test bien ajouté.");
	        a.show();
			Stage primaryStage=new Stage();
			Stage stage = (Stage) Ajouter.getScene().getWindow();
		    stage.close();
		}else { result.setText("Test n'est pas ajouté, Vérifier les informations entrées.");}
	}
	
	public void insertMin(String valRef,int id_cat,int id_unit,String idRecipient,String idTypeEchantillon){

		valRef=">= "+min.getText();
		boolean res_insertion=SQLMethods.RunSqlCom("INSERT INTO test (test,alias,catégorie,sousCatégorie,unite,min,prix,"
				+ "type_recipient,type_echantillon,valeur_references,TempsMin,TempsMax) VALUES ('"+test.getText()+ "','"
				+alias.getText()+"',"+id_cat+",'"+sousCatégorie.getText()+ "',"+id_unit+","+min.getText()+","+prix.getText()
				+","+idRecipient+","+idTypeEchantillon+",'"+valRef+"',"+TempsMin.getText()+","+TempsMax.getText()+")");
		if(res_insertion) {
			//result.setText(" Test bien ajouté.");
			Alert a=new Alert(Alert.AlertType.INFORMATION);
	        a.setContentText(" Test bien ajouté.");
	        a.show();
			Stage primaryStage=new Stage();
			Stage stage = (Stage) Ajouter.getScene().getWindow();
		    stage.close();
		}else { result.setText("Test n'est pas ajouté, Vérifier les informations entrées.");}
	}

	@FXML 
	public void Annuler(final ActionEvent actionEvent) throws IOException {
		Stage primaryStage = new Stage();
		Stage stage = (Stage) Annuler.getScene().getWindow();
	    stage.close();
	}
}