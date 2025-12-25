package Controllers.Employees;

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

public class AjouterEmploye implements Initializable{

	@FXML private BorderPane Content;
	@FXML private Button Ajouter;
		
	//Info Employe
    @FXML private TextField nom,prenom,email,tel,pseudo;
	@FXML private ComboBox<String> type;
	@FXML private TextArea adresse;
	@FXML private PasswordField password;
	
	@FXML private Label result;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
        ObservableList<String> data=FXCollections.observableArrayList();
		data.add("admin");data.add("autre");
		type.setItems(data);
	}
	
	@FXML
    public void AjouterEmp(final ActionEvent actionEvent) throws IOException { 
		
		String code_emp=null;
		result.setText("");
		//ajouter médecin
		if((nom.getText()!="")&&(prenom.getText()!="")&&(email.getText()!="")&&(password.getText()!="")
				&&(adresse.getText()!="")&&(tel.getText()!="")&&(pseudo.getText()!="")) {
			code_emp=(nom.getText()).substring(0,1)+""+(prenom.getText()).substring(0,1)+""
				+(tel.getText()).substring(8,10)+""+type.getValue();
			
			boolean res=SQLMethods.RunSqlCom("INSERT INTO employe(first_name,last_name,email,tel,type,pseudo,password,code,address)"
					+ "VALUES ('"+nom .getText()+"','"+prenom .getText()+"','"+email.getText()+"','"+tel.getText()+"','"
					+type.getValue()+"','"+pseudo .getText()+"','"+password.getText()+"','"+code_emp+"','"+adresse.getText()+"')");
			if(res) {result.setText("Employé bien ajouté.");}
			else { result.setText("Employé n'est pas ajouté.");}
		}
    }
	
	@FXML public void nouveauEmp(final ActionEvent actionEvent) throws IOException {
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionEmployesAjouter.fxml"));
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
	}
	
	@FXML public void ancientEmp(final ActionEvent actionEvent) throws IOException {
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionEmployesChercher.fxml"));
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
	}
	
	@FXML public void listeEmp(final ActionEvent actionEvent) throws IOException {
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionEmployesListeEmployes.fxml"));
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
	}
}