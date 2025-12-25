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

public class AjouterMedecin implements Initializable{
	@FXML private Button Ajouter;
		
	//Info Médecin
    @FXML private TextField nom_medecin;
	@FXML private TextField prenom_medecin;
	@FXML private ComboBox<String> spesiality_med;
	@FXML private TextField email_medecin;
	@FXML private TextArea adresse_medecin;
	@FXML private TextField tel_medecin;
	
	@FXML private Label result;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
        ObservableList<String> data=FXCollections.observableArrayList();
		ResultSet res=SQLMethods.select("select * from specialtie order by libelle");
		try {
			while (res.next()) {
				data.add(res.getString(2));
			}
		} catch (SQLException e) { e.printStackTrace();}
		spesiality_med.setItems(data);
	}
	
	@FXML
    public void AjouterMed(final ActionEvent actionEvent) throws IOException { 
		
		int id_spec=0;String code_med=null;String code_spec=null;
		ResultSet spec=SQLMethods.select("select * from specialtie where libelle ='"+spesiality_med.getValue()+"'");
		
		try { while (spec.next()) { id_spec=spec.getInt(1);code_spec=spec.getString(3);} } 
		catch (SQLException e) { e.printStackTrace(); }
		result.setText("");
		//ajouter médecin
		if((nom_medecin.getText()!="")&&(prenom_medecin.getText()!="")&&(email_medecin.getText()!="")
				&&(adresse_medecin.getText()!="")&&(tel_medecin.getText()!="")) {
			code_med=(nom_medecin.getText()).substring(0,1)+""+(prenom_medecin.getText()).substring(0,1)+"/"+code_spec;
			boolean res=SQLMethods.RunSqlCom("INSERT INTO medecin(first_name,last_name,speciality,code,tel,email,address) "
					+ "VALUES ('"+nom_medecin.getText()+"','"+prenom_medecin.getText()+"',"+id_spec+",'"+code_med+"','"
					+tel_medecin.getText()+"','"+email_medecin.getText()+"','"+adresse_medecin.getText()+"')");
			if(res) {
				result.setText("Médecin bien ajouté, aller à l'interface ancient patient pour sélectionner le nouveau patient.");
				//////////////////////////////////////////////////
				nom_medecin.setText("");prenom_medecin.setText("");
				email_medecin.setText("");adresse_medecin.setText("");tel_medecin.setText("");
				//////////////////////////////////////////////////
				Alert a=new Alert(Alert.AlertType.INFORMATION);
		        a.setContentText("Médecin bien ajouté, aller à l'interface ancient Médecin pour sélectionner le Médecin ajouté.");
		        a.show();
			}else { result.setText("Médecin n'est pas ajouté.");}
		}else {result.setText(result.getText()+"Remplir les champs obligatoire");}
    }
	
}