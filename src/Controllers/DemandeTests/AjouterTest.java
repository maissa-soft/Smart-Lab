package Controllers.DemandeTests;

import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import Models.*;
import javafx.collections.*;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class AjouterTest implements Initializable{
	
	@FXML private BorderPane Content;
	@FXML private Button Annuler,Ajouter; 
	@FXML private TextField test,alias,categorie_mere,valeur_references,prix;
	@FXML private ComboBox<String> unite,recipient,listeCategorie;
	@FXML private Label result;
	
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) { 
		//Récupérer les récipients
		ObservableList<String> recipients=FXCollections.observableArrayList();   
		ResultSet res1=SQLMethods.select("SELECT * FROM recipient");
		try { while (res1.next()) {System.out.println(res1.getInt(1)); recipients.add(res1.getInt(1)+": "+res1.getString(2)+" "+res1.getString(4));} } 
		catch (SQLException e) { e.printStackTrace();}
		recipient.setItems(recipients);
		
		//Récupérer les unitées
		ObservableList<String> unites=FXCollections.observableArrayList();  
		ResultSet res2=SQLMethods.select("SELECT * FROM unite");
		try { while (res2.next()) { unites.add(res2.getString(2));} } 
		catch (SQLException e) { e.printStackTrace();}
		unite.setItems(unites); 
	}
	
	@FXML 
	public void Ajouter(final ActionEvent actionEvent) throws IOException { 
		System.out.println("Ajouter");
		result.setText("");
		if((unite.getValue()!="Choisir l'unité de mesure")&&(test.getText()!="")&&(recipient.getValue()!="Choisir le type de récipient")
				&&(prix.getText()!="")&&(valeur_references.getText()!="")&&(alias.getText()!="")
				&&(!(listeCategorie.getValue()).equals("Sélectionner la catégorie"))) {
		
			int id_unit=0;
			ResultSet res=SQLMethods.select("SELECT * FROM unite WHERE libelle='"+unite.getValue()+"'");
			try { while (res.next()) { id_unit=res.getInt(1);} } 
			catch (SQLException e) { e.printStackTrace();}
			
			//////
			final String SEPARATEUR = ":";
	        String conte =recipient.getValue();
	        String mots[] = conte.split(SEPARATEUR);
	        String idRecipient=(mots[0]);
	        //////
	        
	        int id_cat=0;
			ResultSet res1=SQLMethods.select("SELECT * FROM categorie WHERE nomCategorie='"+listeCategorie.getValue()+"'");
			try { while (res1.next()) { id_cat=res1.getInt(1);} } 
			catch (SQLException e) { e.printStackTrace();}
			
			boolean res_insertion=SQLMethods.RunSqlCom("INSERT INTO test"
					+ "(test,alias,catégorie,sousCatégorie,unite,valeur_references,prix,type_recipient) "
					+ "VALUES ('"+test.getText()+"','"+alias.getText()+"',"+id_cat+",'"+categorie_mere.getText()
					+"',"+id_unit+",'"+valeur_references.getText()+"',"+prix.getText()+","+idRecipient+")");
			if(res_insertion) {
				result.setText(result.getText()+" Test bien ajouté.");
			}else { result.setText(result.getText()+" Test n'est pas ajouté, Vérifier les informations entrées.");}
			
		}else {
			result.setText("Remplir les champs obligatoires.");
		}
	}
	@FXML 
	public void Annuler(final ActionEvent actionEvent) throws IOException {
		Stage primaryStage=new Stage();
		Stage stage = (Stage) Annuler.getScene().getWindow();
	    stage.close();
	}
}