package Controllers.Patients;

import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

import Models.Patient;
import Models.SQLMethods;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Callback;

public class ListePatients implements Initializable{
	
	@FXML private BorderPane Content;
	
	@FXML private TableView<Patient> tablePatient;
	@FXML private TableColumn<Patient, String> id,nom,prenom,age,tel,email,assurance ;
    @FXML private TableColumn details ;
    
    @FXML private TextField recherche;
    
    public static Patient patientAModifier;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		ObservableList<Patient> dataPat=FXCollections.observableArrayList();       		
		ResultSet res=SQLMethods.select("SELECT patient.id,file_number,first_name,last_name,email,tel,birthday,gender,address,"
				+ "insurance_number,patient.code,date_abonnement,promotion,type_promotion,type_assurance, barcode,w.name FROM "
				+ "patient,wilayas w WHERE w.id=patient.wilaya order by first_name");
		try {
			while (res.next()) {
				dataPat.add( new Patient(res.getInt(1),res.getString(3),res.getString(4),res.getString(7),res.getString(9),
								res.getString(6),res.getString(5),res.getString(8),res.getString(10),res.getString(2),
								res.getString(17)));
			}
		} catch (SQLException e) { e.printStackTrace();}
		
		id.setCellValueFactory(new PropertyValueFactory<Patient,String>("num_file"));
		nom.setCellValueFactory(new PropertyValueFactory<Patient,String>("nom"));
		prenom.setCellValueFactory(new PropertyValueFactory<Patient,String>("prenom"));
		age.setCellValueFactory(new PropertyValueFactory<Patient,String>("date_nais"));
		email.setCellValueFactory(new PropertyValueFactory<Patient,String>("email"));
		tel.setCellValueFactory(new PropertyValueFactory<Patient,String>("tel"));
		assurance.setCellValueFactory(new PropertyValueFactory<Patient,String>("assurance"));
		
		Callback<TableColumn<Patient, String>,TableCell<Patient, String>> cellFactory=(param)->{
			final TableCell<Patient, String> cell=new TableCell<Patient, String>(){
				@Override
		        public void updateItem(String item, boolean empty) {
					super.updateItem(item, empty);
					if(empty) { 
						setGraphic(null);setText(null); 
		        	}else { 
		        		final Button detailsButton=new Button("Modifier"); 
		    	    	detailsButton.setOnAction(event->{
		    		    	patientAModifier=getTableView().getItems().get(getIndex());
		    			    /*Alert a=new Alert(Alert.AlertType.INFORMATION);
		    		        a.setContentText(p.getNum_file()+":"+p.getNom()+" "+p.getPrenom());
		    		        a.show();*/
		    		    	modifier();
		    	    	});
		    		    setGraphic(detailsButton);
		    		    setText(null);
		            }
		        }
	         };
	         return cell;
		};
	    details.setCellFactory(cellFactory);
		tablePatient.setVisible(true);
		// Wrap the ObservableList in a FilteredList (initially display all data).
        FilteredList<Patient> filteredData = new FilteredList<>(dataPat, b -> true);
		// 2. Set the filter Predicate whenever the filter changes.
        recherche.textProperty().addListener((observable, oldValue, newValue) -> {
			filteredData.setPredicate(employee -> {
				// If filter text is empty, display all persons.				
				if (newValue == null || newValue.isEmpty()) { return true; }
				// Compare first name and last name of every person with filter text.
				String lowerCaseFilter = newValue.toLowerCase();
				// Filter matches Nom,Prenom, ....
				if (employee.getNom().toLowerCase().indexOf(lowerCaseFilter) != -1 ) { return true; }
				else if (employee.getPrenom().toLowerCase().indexOf(lowerCaseFilter) != -1) { return true; }
				else if(employee.getEmail().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
				else if(employee.getTel().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
				else if(employee.getNum_file().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
				else if((employee.getAssurance()+"").toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
				else if(employee.getDate_nais().toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
				else  return false; // Does not match.
			});
		});
		// 3. Wrap the FilteredList in a SortedList. 
		SortedList<Patient> sortedData = new SortedList<>(filteredData);
		// 4. Bind the SortedList comparator to the TableView comparator.
		// 	  Otherwise, sorting the TableView would have no effect.
		sortedData.comparatorProperty().bind(tablePatient.comparatorProperty());
		// 5. Add sorted (and filtered) data to the table.
		tablePatient.setItems(sortedData);
	}
	
	@FXML public void ancientPat(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionPatientsChercher.fxml"));
		//NouveauMed.setStyle("-fx-background-color: #9ab4e2;");
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
    }

	@FXML public void nouveauPat(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionPatientsAjouter.fxml"));
		//NouveauMed.setStyle("-fx-background-color: #9ab4e2;");
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
    }
	
	@FXML public void listePat(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionPatientsListe.fxml"));
		//NouveauMed.setStyle("-fx-background-color: #9ab4e2;");
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
    }
	
	private void modifier() {
		try {
			Parent root = FXMLLoader.load(getClass().getResource("/Interfaces/GestionPatientsModifier.fxml"));
			Scene scene = new Scene(root,700,400);
			Stage primaryStage=new Stage();
			primaryStage.setScene(scene);
			primaryStage.centerOnScreen();
			primaryStage.setTitle("Modification d'un patient");
			primaryStage.show();
		}catch(Exception e) { e.printStackTrace();}
	}
}