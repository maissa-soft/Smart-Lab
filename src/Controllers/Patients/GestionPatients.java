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
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import javafx.util.Callback;

public class GestionPatients implements Initializable{
	@FXML private BorderPane Content;	
	
	@FXML private ComboBox<String> listePatCombo;
	@FXML private TableView<Patient> PatTable;
	@FXML private TableColumn<Patient, String> id,nom,prenom,naissance,tel,email;
    @FXML private TableColumn<Patient, Integer> assurance ;
    @FXML private TableColumn details ;
	
    private ObservableList<String> data=FXCollections.observableArrayList();
    
    @FXML private Label result;
    @FXML private TextField ChercherParinsurance_number;
    
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		if(listePatCombo!=null) {
			ResultSet res=SQLMethods.select("select * from patient ORDER BY first_name");
			try {
				while (res.next()) {
					data.add( new String(res.getString(2)+": "+res.getString(3)+" "+res.getString(4)) );	
					//id,nom,prenom,date_nais,adresse,tel,email,genre,assurance) {
				}
				listePatCombo.setItems(data);
			} catch (SQLException e) { e.printStackTrace(); }
		}

	}
	
	@FXML
    public void Action(final ActionEvent actionEvent) throws IOException { 
		ObservableList<Patient> dataPat=FXCollections.observableArrayList();
		
		//System.out.println(listePat.getValue());
		final String SEPARATEUR = ":";
        String conte =listePatCombo.getValue();
        String mots[] = conte.split(SEPARATEUR);
        String code_pat_selec=(mots[0]);
        
		ResultSet res=SQLMethods.select("SELECT patient.id,file_number,first_name,last_name,email,tel,birthday,gender,address,"
				+ "insurance_number,patient.code,date_abonnement,promotion,type_promotion,type_assurance, barcode,w.name FROM "
				+ "patient,wilayas w WHERE w.id=patient.wilaya and file_number='"+code_pat_selec+"'");
		try {
			while (res.next()) {
				dataPat.add( new Patient(res.getInt(1),res.getString(3),res.getString(4),res.getString(7),
						                 res.getString(9),res.getString(6),res.getString(5),res.getString(8),
						                 res.getString(10),res.getString(2),res.getString(17)));
			}
		} catch (SQLException e) { e.printStackTrace();}
		//id.setCellValueFactory(new PropertyValueFactory<Patient,Integer>("id"));
		id.setCellValueFactory(new PropertyValueFactory<Patient,String>("num_file"));
		nom.setCellValueFactory(new PropertyValueFactory<Patient,String>("nom"));
		prenom.setCellValueFactory(new PropertyValueFactory<Patient,String>("prenom"));
		naissance.setCellValueFactory(new PropertyValueFactory<Patient,String>("date_nais"));
		email.setCellValueFactory(new PropertyValueFactory<Patient,String>("email"));
		tel.setCellValueFactory(new PropertyValueFactory<Patient,String>("tel"));
		assurance.setCellValueFactory(new PropertyValueFactory<Patient,Integer>("assurance"));
		
		Callback<TableColumn<Patient, String>,TableCell<Patient, String>> cellFactory=(param)->{
			final TableCell<Patient, String> cell=new TableCell<Patient, String>(){
				@Override
		        public void updateItem(String item, boolean empty) {
					super.updateItem(item, empty);
					if(empty) { 
						setGraphic(null);setText(null); 
		        	}else { 
		        		final Button detailsButton=new Button("Plus de détails"); 
		    	    	detailsButton.setOnAction(event->{
		    		    	Patient p=getTableView().getItems().get(getIndex());
		    			    Alert a=new Alert(Alert.AlertType.INFORMATION);
		    		        a.setContentText(p.getNum_file()+":"+p.getNom()+" "+p.getPrenom());
		    		        a.show();
		    	    	});
		    		    setGraphic(detailsButton);
		    		    setText(null);
		            }
		        }
	         };
	         return cell;
		};
	    details.setCellFactory(cellFactory);
		//details.setText("Voir Détails");
		PatTable.setItems(dataPat);
		PatTable.setVisible(true);
    }
	
	@FXML
    public void ancientPat(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionPatientsChercher.fxml"));
		//NouveauMed.setStyle("-fx-background-color: #9ab4e2;");
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
    }
	
	@FXML
    public void nouveauPat(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionPatientsAjouter.fxml"));
		//NouveauMed.setStyle("-fx-background-color: #9ab4e2;");
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
    }
	@FXML
    public void listePat(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionPatientsListe.fxml"));
		//NouveauMed.setStyle("-fx-background-color: #9ab4e2;");
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
    }
	
	@FXML public void Selectionner(final ActionEvent actionEvent) throws IOException { 
    	PatTable.refresh();
    	PatTable.setVisible(true);
    	final String SEPARATEUR=":";String conte=listePatCombo.getValue();
    	String mots[]=conte.split(SEPARATEUR);String codePat=(mots[0]);
		ResultSet res=SQLMethods.select("SELECT patient.id,file_number,first_name,last_name,email,tel,birthday,gender,address,\"\r\n"
				+ "insurance_number,patient.code,date_abonnement,promotion,type_promotion,type_assurance, barcode,w.name FROM \"\r\n"
				+ "patient,wilayas w WHERE w.id=patient.wilaya and file_number='"+codePat+"'");
		ObservableList<Patient> dataPat=FXCollections.observableArrayList();    
		try {
			while (res.next()) {dataPat.add(new Patient(res.getInt(1),res.getString(3),res.getString(4),
					                        res.getString(7),res.getString(9),res.getString(6),res.getString(5),
					                        res.getString(8),res.getString(10),res.getString(2),res.getString(17)));}
		} catch (SQLException e) { e.printStackTrace();}
		
		id.setCellValueFactory(new PropertyValueFactory<Patient,String>("num_file"));
		nom.setCellValueFactory(new PropertyValueFactory<Patient,String>("nom"));
		prenom.setCellValueFactory(new PropertyValueFactory<Patient,String>("prenom"));
		naissance.setCellValueFactory(new PropertyValueFactory<Patient,String>("date_nais"));
		email.setCellValueFactory(new PropertyValueFactory<Patient,String>("email"));
		tel.setCellValueFactory(new PropertyValueFactory<Patient,String>("tel"));
		assurance.setCellValueFactory(new PropertyValueFactory<Patient,Integer>("assurance"));
		PatTable.setItems(dataPat);
    }
	
	@FXML public void Chercher(final ActionEvent actionEvent) throws IOException { 
		if(ChercherParinsurance_number.getText()!="") {
			ResultSet res=SQLMethods.select("SELECT patient.id,file_number,first_name,last_name,email,tel,birthday,gender,address,"
					+ "insurance_number,patient.code,date_abonnement,promotion,type_promotion,type_assurance, barcode,w.name FROM"
					+ "patient,wilayas w WHERE w.id=patient.wilaya and insurance_number='"+
		                                     ChercherParinsurance_number.getText()+"'");
			ObservableList<Patient> dataPat=FXCollections.observableArrayList();   
			try {
				while (res.next()) {
					dataPat.add(new Patient(res.getInt(1),res.getString(3),res.getString(4),res.getString(7),res.getString(9),
							res.getString(6),res.getString(5),res.getString(8),res.getString(10),res.getString(2),res.getString(17)));
				}
			} catch (SQLException e) { e.printStackTrace();}
			if(dataPat.size()==0) { result.setText("Aucun patient avec cet numéro."); }
			else {
				PatTable.getProperties().put("tableRefreshKey", Boolean.TRUE);
		    	PatTable.setVisible(true);
				id.setCellValueFactory(new PropertyValueFactory<Patient,String>("num_file"));
				nom.setCellValueFactory(new PropertyValueFactory<Patient,String>("nom"));
				prenom.setCellValueFactory(new PropertyValueFactory<Patient,String>("prenom"));
				naissance.setCellValueFactory(new PropertyValueFactory<Patient,String>("date_nais"));
				email.setCellValueFactory(new PropertyValueFactory<Patient,String>("email"));
				tel.setCellValueFactory(new PropertyValueFactory<Patient,String>("tel"));
				assurance.setCellValueFactory(new PropertyValueFactory<Patient,Integer>("assurance"));
				PatTable.setItems(dataPat);
			}
		}else {result.setText("Entrer le numéro de télephone SVP."); }
	}
}