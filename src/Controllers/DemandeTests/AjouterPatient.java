package Controllers.DemandeTests;

import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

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

public class AjouterPatient implements Initializable{
	@FXML private ComboBox<String> type_promotion;
	@FXML private RadioButton Ancienpatient;
	@FXML private RadioButton ListePatients;
	@FXML private GridPane GridContent;
	@FXML private Button Ajouter;
	
	//Info Patient
	@FXML private TextField nom;
	@FXML private TextField prenom;
	@FXML private DatePicker Date_Nais;
	@FXML private TextField email;
	@FXML private RadioButton Gender_mas;
	@FXML private RadioButton Gender_fem;
	@FXML private TextArea adresse;
	@FXML private TextField tel;
	@FXML private ComboBox<String> TypeAssurance;
	@FXML private TextField assurance;
	
	@FXML private RadioButton promo_non;
	@FXML private RadioButton promo_oui;
	
	@FXML private Label result;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		TypeAssurance.getItems().addAll("CASNOS","CNAS","Autre");
		TypeAssurance.setOnAction(actionEvent->{ assurance.setVisible(true);});
		
        /*ObservableList<String> data=FXCollections.observableArrayList();
		ResultSet res=SQLMethods.select("select * from specialtie order by libelle");
		try {
			while (res.next()) {
				data.add(res.getString(2));
			}
		} catch (SQLException e) { e.printStackTrace();}
		spesiality_med.setItems(data);*/
	}
	
	
	@FXML
    public void promotion(final ActionEvent actionEvent) throws IOException { 
		if(promo_oui.isSelected()) {
			ObservableList<String> list=FXCollections.observableArrayList();
			list.addAll("Gift","Réduction 40%","Age 10%");
			type_promotion.setItems(list);
			type_promotion.setVisible(true);
		}
		if(promo_non.isSelected()) {
			type_promotion.setVisible(false);
		}
    }
	
	@FXML
    public void SocialSecurity(final ActionEvent actionEvent) throws IOException { 
		assurance.setVisible(true);
    }
	
	@FXML
    public void AjouterPatient(final ActionEvent actionEvent) throws IOException { 
		
		String genre,code_mal=null,promotion; LocalDate s=Date_Nais.getValue();
		if(promo_oui.isSelected()) { promotion="oui";}else{ promotion="non";}
		
		result.setText("");
		if(Gender_mas.isSelected()) {genre=("Masculin");}else {genre=("Fémenin");}
		//Ajouter patient
		if((nom.getText()!="")&&(prenom.getText()!="")&&(Date_Nais.getValue()!=null)&&(email.getText()!="")
				&&(adresse.getText()!="")&&(tel.getText()!="")) {
			
			if(tel.getText().length()==10) {
				
				code_mal=(nom.getText()).substring(0,1)+""+(prenom.getText()).substring(0,1)+""
						+(tel.getText()).substring(8,10)+""+(s.toString()).substring(2,4);
				boolean res_insertion=SQLMethods.RunSqlCom("INSERT INTO patient(file_number,first_name,last_name,email,tel,birthday,gender,address,"
						+ "insurance_number,date_abonnement,type_promotion,promotion,type_assurance) VALUES ('"+code_mal+"','"+nom.getText()+"','"+prenom.getText()+"','"+email.getText()+"','"
						+tel.getText()+"','"+Date_Nais.getValue()+"','"+genre+"','"+adresse.getText()+"',"+assurance.getText()+",'2022-11-10','"
						+type_promotion.getValue()+"','"+promotion+"','"+TypeAssurance.getValue()+"')");
				if(res_insertion) {
					result.setText("Patient bien ajouté, aller à l'interface ancient patient pour sélectionner le nouveau patient.");
					//////////////////////////////////////////////////
					type_promotion.setVisible(false);nom.setText("");prenom.setText("");Date_Nais.setValue(null);
					email.setText("");adresse.setText("");tel.setText("");assurance.setVisible(false);promo_non.setSelected(true);
					//////////////////////////////////////////////////
					Alert a=new Alert(Alert.AlertType.INFORMATION);
    		        a.setContentText("Patient bien ajouté, aller à l'interface ancient patient pour sélectionner le patient ajouté.");
    		        a.show();
    		        
				}else { result.setText(" Patient n'est pas ajouté, Vérifier les informations entrées.");}
			
			}else { result.setText(result.getText()+"Numéro de Tel doit contenir 10 chiffre");}
		
		}else { result.setText(result.getText()+"Remplir les champs obligatoire");}	
    }
}