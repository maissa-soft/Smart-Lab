package Controllers.DemandeTests;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.Date;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;

import com.barcodelib.barcode.Linear;

import Controllers.Connexion.Connexion;
import Models.*;
import javafx.collections.*;
import javafx.collections.transformation.*;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import javafx.util.Callback;

public class DemandeTests implements Initializable{
	
	@FXML private BorderPane Content,BorderContentDemandeTest;
	@FXML private Button suivantMed,suivantPat,suivantTest,suivantTransaction,precedentTest,precedentMed,precedentTransaction;
	
	@FXML private RadioButton AncientPat,NouveauPat,AncientMed,NouveauMed,Urgent,Normal,oui,non;
	
	@FXML private TableView<Patient> PatTable;
	@FXML private TableColumn<Patient, String> id,nom,prenom,naissance,tel,email;
    @FXML private TableColumn<Patient, Integer> assurance;
    
    @FXML private TableView<Medecin> MedTable;
    @FXML private TableColumn<Medecin, String> idMed,nomMed,prenomMed,spesiality,telMed,emailMed,adresse;
   
    @FXML private ComboBox<String> listePat,listeMed;
  
    @FXML private TextField ChercherParinsurance_number,recherche;
    
    @FXML private TableView<Test> tests;
    @FXML private TableColumn<Test, String> test,alias,categorie,categorie_mere,typeEchantillon,typeRecipient;
    @FXML private TableColumn<Test, Float> prix;
    @FXML private TableColumn select;
    
    private static Patient patient;
    private static Medecin medecin;
    private ObservableList<Test> listeTests=FXCollections.observableArrayList();
    private static ObservableList<Test> listeDemandeTests=FXCollections.observableArrayList();
    
    @FXML private Label labelPatient,labelMedecin,prixTotale,result;
   
    @FXML private TableView<Test> demandeTest;
    @FXML private TableColumn<Test, String> testDemande,aliasDemande,categorieDemande,typeRecipientDemande,typeEchantillonDemande;
    @FXML private TableColumn<Test, Float> prixDemande;
    
    @FXML private TableView<DemandeTest> demandeTests;
    @FXML private TableColumn<DemandeTest, Integer> idDemande;
    @FXML private TableColumn<DemandeTest, String> patientDemande,medecinDemande,priorite,etat,responsable,dateCreation,dateEcheance,nomTest;
    @FXML private TableColumn couleur;
    
    private float prixtot=0;
    
	@Override public void initialize(URL arg0, ResourceBundle arg1) { 
		addPatient();addMedecin();addTests();demandeTest();demandeTests();listePatients();listeMedecins();
	}
	
	@FXML public void suivant(final ActionEvent actionEvent) throws IOException {  
		if (actionEvent.getSource() == suivantPat)  SuivantPatient(); 
		if (actionEvent.getSource() == suivantMed)  SuivantMedecin(); 
		if(actionEvent.getSource() == suivantTest)  SuivantTest();
		if(actionEvent.getSource() == suivantTransaction) SuivantTransaction(); 
	}
	
    @FXML public void precedent(final ActionEvent actionEvent) throws IOException {  
		if (actionEvent.getSource() == precedentMed) PrecedentMedecin();
		if(actionEvent.getSource() == precedentTest) PrecedentTest();
		if(actionEvent.getSource() == precedentTransaction) PrecedentTransaction();
	}
	
	@FXML public void Chercher(final ActionEvent actionEvent) throws IOException { 
		if(ChercherParinsurance_number.getText()!="") {
			ResultSet res=SQLMethods.select("SELECT patient.id,file_number,first_name,last_name,email,tel,birthday,gender,address,"
					+ "insurance_number,patient.code,date_abonnement,promotion,type_promotion,type_assurance, barcode,w.name FROM"
					+ "patient,wilayas w WHERE w.id=patient.wilaya and insurance_number='"+ChercherParinsurance_number.getText()+"'");
			ObservableList<Patient> dataPat=FXCollections.observableArrayList();   
			try {
				while (res.next()) {
					patient=new Patient(res.getInt(1),res.getString(3),res.getString(4),res.getString(7),res.getString(9),
							res.getString(6),res.getString(5),res.getString(8),res.getString(10),res.getString(2),res.getString(17));
					dataPat.add(patient);
				}
			} catch (SQLException e) { e.printStackTrace();}
			if(dataPat.size()==0) { result.setText("Aucun patient avec cet numéro."); }
			else {
				PatTable.getProperties().put("tableRefreshKey", Boolean.TRUE);
		    	PatTable.setVisible(true);
		    	suivantPat.setVisible(true);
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
	
	@FXML public void ChercherMed(final ActionEvent actionEvent) throws IOException { 
		if(ChercherParinsurance_number.getText()!="") {
			ObservableList<Medecin> dataPat=FXCollections.observableArrayList();       
			ResultSet res=SQLMethods.select("SELECT m.id, first_name,last_name,address,tel,email,libelle as speciality,m.code "
					+ "from medecin m,specialtie y where m.speciality=y.id and tel='"+ChercherParinsurance_number.getText()+"'");
			try {
				while (res.next()) {
					medecin=new Medecin(res.getInt(1),res.getString(2),res.getString(3),res.getString(4),res.getString(5),
							res.getString(6),res.getString(7),res.getString(8));
					dataPat.add( medecin);
				}
			} catch (SQLException e) { e.printStackTrace();}
			
			if(dataPat.size()==0) { result.setText("Aucun médecin avec cet numéro."); }
			else {
				MedTable.getProperties().put("tableRefreshKey", Boolean.TRUE);
		    	MedTable.setVisible(true);
		    	//suivantMed.setVisible(true);
		    	idMed.setCellValueFactory(new PropertyValueFactory<Medecin,String>("code"));
				nomMed.setCellValueFactory(new PropertyValueFactory<Medecin,String>("nom"));
				prenomMed.setCellValueFactory(new PropertyValueFactory<Medecin,String>("prenom"));
				spesiality.setCellValueFactory(new PropertyValueFactory<Medecin,String>("speciality"));
				emailMed.setCellValueFactory(new PropertyValueFactory<Medecin,String>("email"));
				telMed.setCellValueFactory(new PropertyValueFactory<Medecin,String>("tel"));
				adresse.setCellValueFactory(new PropertyValueFactory<Medecin,String>("adresse"));
				MedTable.setItems(dataPat);
				MedTable.setItems(dataPat);
			}
		}else {result.setText("Entrer le numéro de télephone SVP."); }
	}
    
    @FXML public void Selectionner(final ActionEvent actionEvent) throws IOException { 
    	PatTable.refresh();
    	PatTable.setVisible(true);
    	suivantPat.setVisible(true);
    	final String SEPARATEUR=":";String conte=listePat.getValue();
    	String mots[]=conte.split(SEPARATEUR);String codePat=(mots[0]);
		ResultSet res=SQLMethods.select("SELECT patient.id,file_number,first_name,last_name,email,tel,birthday,gender,address,"
				+ "insurance_number,patient.code,date_abonnement,promotion,type_promotion,type_assurance, barcode,w.name FROM"
				+ "patient,wilayas w WHERE w.id=patient.wilaya and file_number='"+codePat+"'");
		ObservableList<Patient> dataPat=FXCollections.observableArrayList();    
		try {
			while (res.next()) {
				patient=new Patient(res.getInt(1),res.getString(3),res.getString(4),res.getString(7),res.getString(9),
						res.getString(6),res.getString(5),res.getString(8),res.getString(10),res.getString(2),res.getString(17));
				dataPat.add(patient);
			}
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
    
    @FXML public void SelectionnerMed(final ActionEvent actionEvent) throws IOException { 
    	MedTable.refresh();
    	MedTable.setVisible(true);
    	final String SEPARATEUR=":";String conte=listeMed.getValue();
    	String codeMed="";
    	if(conte!=null) { String mots[]=conte.split(SEPARATEUR);codeMed=(mots[0]); }
		ResultSet res=SQLMethods.select("SELECT m.id, first_name,last_name,address,tel,email,libelle as speciality,m.code "
				+ "from medecin m,specialtie y where m.speciality=y.id and m.code='"+codeMed+"'");
		ObservableList<Medecin> dataPat=FXCollections.observableArrayList();    
		try {
			while (res.next()) {
				medecin=new Medecin(res.getInt(1),res.getString(2),res.getString(3),res.getString(4),res.getString(5),
						res.getString(6),res.getString(7),res.getString(8));
				dataPat.add( medecin);
			}
		} catch (SQLException e) { e.printStackTrace();}
		
		idMed.setCellValueFactory(new PropertyValueFactory<Medecin,String>("code"));
		nomMed.setCellValueFactory(new PropertyValueFactory<Medecin,String>("nom"));
		prenomMed.setCellValueFactory(new PropertyValueFactory<Medecin,String>("prenom"));
		spesiality.setCellValueFactory(new PropertyValueFactory<Medecin,String>("speciality"));
		emailMed.setCellValueFactory(new PropertyValueFactory<Medecin,String>("email"));
		telMed.setCellValueFactory(new PropertyValueFactory<Medecin,String>("tel"));
		adresse.setCellValueFactory(new PropertyValueFactory<Medecin,String>("adresse"));
		MedTable.setItems(dataPat);
    }
	
	@FXML public void RadioSelected(final ActionEvent actionEvent) throws IOException { 
		if(NouveauPat.isSelected()) {
			BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/DemandeTestNouveauPatient.fxml"));
			ObservableList<Node> childrens = BorderContentDemandeTest.getChildren();
			BorderContentDemandeTest.getChildren().removeAll(childrens);
			BorderContentDemandeTest.setCenter(p);
		}
		if(AncientPat.isSelected()) {
			BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/DemandeTestPatient.fxml"));
			ObservableList<Node> childrens = BorderContentDemandeTest.getChildren();
			Content.getChildren().removeAll(childrens);
			Content.setCenter(p);
		}
	}

	@FXML public void RadioSelectedMed(final ActionEvent actionEvent) throws IOException { 
		if(NouveauMed.isSelected()) {
			BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/DemandeTestNouveauMédecin.fxml"));
			ObservableList<Node> childrens = BorderContentDemandeTest.getChildren();
			BorderContentDemandeTest.getChildren().removeAll(childrens);
			BorderContentDemandeTest.setCenter(p);
		}
		if(AncientMed.isSelected()) {
			BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/DemandeTestMedecin.fxml"));
			ObservableList<Node> childrens = BorderContentDemandeTest.getChildren();
			Content.getChildren().removeAll(childrens);
			Content.setCenter(p);
		}
	}
	
	@FXML public void ListeDemandes(final ActionEvent actionEvent) throws IOException { 
			BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/DemandeTestListeTests.fxml"));
			ObservableList<Node> childrens = BorderContentDemandeTest.getChildren();
			Content.getChildren().removeAll(childrens);
			Content.setCenter(p);
	}
	
	@FXML public void InfoPatient(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/DemandeTestPatient.fxml"));
		ObservableList<Node> childrens = BorderContentDemandeTest.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
	}
	
	@FXML public void transfertDonnees(final ActionEvent actionevent) throws IOException{
		if(oui.isSelected()) {float p=prixtot+200;prixTotale.setText(" "+p);}
		else {prixTotale.setText(" "+prixtot);}
	}
	
	private void addPatient() {
		if(PatTable!=null) { 
			PatTable.setVisible(false);suivantPat.setVisible(false);
			ObservableList<Patient> dataPat=FXCollections.observableArrayList();  
			if(patient!=null) {
				dataPat.add(patient);
				PatTable.setVisible(true);
				PatTable.getProperties().put("tableRefreshKey", Boolean.TRUE);
		    	suivantPat.setVisible(true);
				id.setCellValueFactory(new PropertyValueFactory<Patient,String>("num_file"));
				nom.setCellValueFactory(new PropertyValueFactory<Patient,String>("nom"));
				prenom.setCellValueFactory(new PropertyValueFactory<Patient,String>("prenom"));
				naissance.setCellValueFactory(new PropertyValueFactory<Patient,String>("date_nais"));
				email.setCellValueFactory(new PropertyValueFactory<Patient,String>("email"));
				tel.setCellValueFactory(new PropertyValueFactory<Patient,String>("tel"));
				assurance.setCellValueFactory(new PropertyValueFactory<Patient,Integer>("assurance"));
				PatTable.setItems(dataPat);
			}
		}
	}
	
	private void addMedecin() {
		if(MedTable!=null) {
			MedTable.setVisible(false);
			ObservableList<Medecin> dataMed=FXCollections.observableArrayList();  
			if(medecin!=null) {
				dataMed.add(medecin);
				MedTable.setVisible(true);
				MedTable.getProperties().put("tableRefreshKey", Boolean.TRUE);
				MedTable.getProperties().put("tableRefreshKey", Boolean.TRUE);
		    	MedTable.setVisible(true);
		    	idMed.setCellValueFactory(new PropertyValueFactory<Medecin,String>("code"));
				nomMed.setCellValueFactory(new PropertyValueFactory<Medecin,String>("nom"));
				prenomMed.setCellValueFactory(new PropertyValueFactory<Medecin,String>("prenom"));
				spesiality.setCellValueFactory(new PropertyValueFactory<Medecin,String>("speciality"));
				emailMed.setCellValueFactory(new PropertyValueFactory<Medecin,String>("email"));
				telMed.setCellValueFactory(new PropertyValueFactory<Medecin,String>("tel"));
				adresse.setCellValueFactory(new PropertyValueFactory<Medecin,String>("adresse"));
				MedTable.setItems(dataMed);
			}
		}
	}

	private void demandeTests() {
		if(demandeTests!=null) { 
			ObservableList<DemandeTest> dataD=FXCollections.observableArrayList();  
			List<DemandeTest> l=new ArrayList();
			ResultSet res=SQLMethods.select("SELECT l.id,pat.first_name,med.first_name,d.priorite,d.date,status,"
					+ "idDemandeTests,test,responsable FROM demande_test d,liststests l,medecin med,patient pat,test t where "
					+ "l.idDemandeTests=d.id and med.id=d.idMedecin and pat.id=d.idPatient and t.id=l.idTest order by "
					+ "dateEcheance");
			if(res!=null) {
				try {
					while (res.next()) {
						String col = null;
						switch(res.getString(6)){
						     case "En retard": col="red"; break;case "Termine": col="blue"; break;
						     case "Valide": col="lightgreen"; break;case "En cours": col="brown"; break;
						}
						if(col==null) {switch(res.getString(4)){case "Urgent": col="yellow"; break;case "Normal": col="green"; break;}}
						dataD.add( new DemandeTest(res.getInt(1),res.getString(2),res.getString(3),
								res.getString(4),res.getString(5),res.getString(6),col,res.getString(8),res.getInt(9)));
						l.add( new DemandeTest(res.getInt(1),res.getString(2),res.getString(3),
								res.getString(4),res.getString(5),res.getString(6),col,res.getString(8),res.getInt(9)));
					}
					
					res=SQLMethods.select("SELECT l.id,pat.first_name,priorite,date,status,idDemandeTests,test,responsable FROM "
							+ "demande_test d,liststests l,patient pat,test t where l.idDemandeTests=d.id and idMedecin is null"
							+ " and pat.id=d.idPatient and t.id=l.idTest order by dateEcheance");
					if(res!=null) {
						while (res.next()) {
							String col = null;
							switch(res.getString(6)){
							     case "En retard": col="red"; break;case "Termine": col="blue"; break;
							     case "Valide": col="lightgreen"; break;case "En cours": col="brown"; break;
							}
							if(col==null) {switch(res.getString(3)){case "Urgent": col="yellow"; break;case "Normal": col="green"; break;}}
							dataD.add( new DemandeTest(res.getInt(1),res.getString(2),null,res.getString(3),res.getString(4),
									res.getString(5),col,res.getString(7),res.getInt(8)));
							l.add( new DemandeTest(res.getInt(1),res.getString(2),null,res.getString(3),res.getString(4),
									res.getString(5),col,res.getString(7),res.getInt(8)));
						}
					}
				} catch (SQLException e) { e.printStackTrace();}
			}
			
			Collections.sort(l, new Comparator<DemandeTest>() {
				@Override
				public int compare(DemandeTest tc1, DemandeTest tc2) { return tc2.getDate().compareTo(tc1.getDate()); }
				});			
			
			dataD=FXCollections.observableList(l);
			
			idDemande.setCellValueFactory(new PropertyValueFactory<DemandeTest,Integer>("id"));
			patientDemande.setCellValueFactory(new PropertyValueFactory<DemandeTest,String>("Patient"));
			medecinDemande.setCellValueFactory(new PropertyValueFactory<DemandeTest,String>("Medecin"));
			priorite.setCellValueFactory(new PropertyValueFactory<DemandeTest,String>("priorite"));
			etat.setCellValueFactory(new PropertyValueFactory<DemandeTest,String>("status"));
			responsable.setCellValueFactory(new PropertyValueFactory<DemandeTest,String>("responsable"));
			dateCreation.setCellValueFactory(new PropertyValueFactory<DemandeTest,String>("date"));
			dateEcheance.setCellValueFactory(new PropertyValueFactory<DemandeTest,String>("date"));
			nomTest.setCellValueFactory(new PropertyValueFactory<DemandeTest,String>("test"));
			Callback<TableColumn<DemandeTest, String>,TableCell<DemandeTest, String>> cellFactory=(param)->{
				final TableCell<DemandeTest, String> cell=new TableCell<DemandeTest, String>(){
					@Override
			        public void updateItem(String item, boolean empty) {
						super.updateItem(item, empty);
						if(empty) { setGraphic(null);setText(null); }
						else { 
			        		final HBox detailsButton=new HBox(); 
			        		detailsButton.setMaxWidth(20);
			        		detailsButton.setMaxHeight(20);
			        		DemandeTest demandeTest=getTableView().getItems().get(getIndex());
			        		detailsButton.setStyle("-fx-background-color: "+demandeTest.getCouleur()+"; ");
			    		    setGraphic(detailsButton);
			    		    setText(null);
			            }
			        }
		         };
		         return cell;
			};	
			couleur.setCellFactory(cellFactory);
			//demandeTests.setItems(dataD);
			
			FilteredList<DemandeTest> filteredData = new FilteredList<>(dataD, b -> true);
	        recherche.textProperty().addListener((observable, oldValue, newValue) -> {
				filteredData.setPredicate(DemandeTestO -> {			
					if (newValue == null || newValue.isEmpty()) { return true; }
					String lowerCaseFilter = newValue.toLowerCase();
					if (DemandeTestO.getPatient().toLowerCase().indexOf(lowerCaseFilter) != -1 ) { return true; }
					else if (DemandeTestO.getMedecin().toLowerCase().indexOf(lowerCaseFilter) != -1) { return true; }
					else if(DemandeTestO.getTest().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
					else if(DemandeTestO.getPriorite().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
					else if(DemandeTestO.getDate().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
					else if((DemandeTestO.getId()+"").toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
					else if(DemandeTestO.getStatus().toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
					else  return false; 
				});
			});
			SortedList<DemandeTest> sortedData = new SortedList<>(filteredData);
			sortedData.comparatorProperty().bind(demandeTests.comparatorProperty());
			demandeTests.setItems(sortedData);
		}
	}

	private void addTests() {
		if(tests!=null) { 
			ObservableList<Test> dataPat=FXCollections.observableArrayList();       
			ResultSet res=SQLMethods.select("SELECT test,alias,nomCategorie,sousCatégorie,r.description,prix,"
					+ "e.nom,t.id FROM test t,typeechantillon e,recipient r,categorie c WHERE e.id=t.type_echantillon"
					+ " and r.id=t.type_recipient and c.id=t.catégorie order by nomCategorie");
			try {
				while (res.next()) { 
					if((res.getString(4)==null)||(res.getString(4)=="")) {
						dataPat.add(new Test(res.getInt(8),res.getString(1),res.getString(2),res.getString(3),"/",null,
								null,res.getString(5),res.getFloat(6),res.getString(7)));
					}else {
						dataPat.add(new Test(res.getInt(8),res.getString(1),res.getString(2),res.getString(3),res.getString(4),null,
								null,res.getString(5),res.getFloat(6),res.getString(7)));
					}	
				}	
			} catch (SQLException e) { e.printStackTrace();}
			test.setCellValueFactory(new PropertyValueFactory<Test,String>("test"));
			alias.setCellValueFactory(new PropertyValueFactory<Test,String>("alias"));
			categorie.setCellValueFactory(new PropertyValueFactory<Test,String>("catégorie"));
			categorie_mere.setCellValueFactory(new PropertyValueFactory<Test,String>("sous_catégorie"));
			prix.setCellValueFactory(new PropertyValueFactory<Test,Float>("prix"));
			typeEchantillon.setCellValueFactory(new PropertyValueFactory<Test,String>("type_echantillon"));
			typeRecipient.setCellValueFactory(new PropertyValueFactory<Test,String>("type_recipient"));
			
			Callback<TableColumn<Test, String>,TableCell<Test, String>> cellFactory=(param)->{
				final TableCell<Test, String> cell=new TableCell<Test, String>(){
					@Override
			        public void updateItem(String item, boolean empty) {
						super.updateItem(item, empty);
						if(empty) { 
							setGraphic(null);setText(null); 
			        	}else { 
			        		final CheckBox modifier=new CheckBox(); 
			        		modifier.setOnAction(event->{
			        			Test t=getTableView().getItems().get(getIndex());
			        			modifier.setId(t.getAlias());
			        			if(modifier.isSelected()) {listeTests.add(t);}
			        			else {listeTests.remove(t);}
			    	    	});		
			    		    setGraphic(modifier);
			    		    setText(null);
			            }
			        }
		         };
		         return cell;
			};
		    select.setCellFactory(cellFactory);
	        FilteredList<Test> filteredData = new FilteredList<>(dataPat, b -> true);
	        recherche.textProperty().addListener((observable, oldValue, newValue) -> {
				filteredData.setPredicate(Teste -> {				
					if (newValue == null || newValue.isEmpty()) { return true; }
					String lowerCaseFilter = newValue.toLowerCase();
					if (Teste.getTest().toLowerCase().indexOf(lowerCaseFilter) != -1 ) { return true; }
					else if (Teste.getAlias().toLowerCase().indexOf(lowerCaseFilter) != -1) { return true; }
					else if(Teste.getCatégorie().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
					//else if(Teste.getCatégorie_mere().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
					else if(Teste.getType_echantillon().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
					else if(Teste.getType_recipient().toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
					else  return false; // Does not match.
				});
			});
			SortedList<Test> sortedData = new SortedList<>(filteredData);
			sortedData.comparatorProperty().bind(tests.comparatorProperty());
			tests.setItems(sortedData);	
		}
	}
	
	private void listePatients() {
		if(listePat!=null) {
			ObservableList<String> liste=FXCollections.observableArrayList(); 
			ResultSet res1=SQLMethods.select("SELECT * FROM patient");
			try { while (res1.next()) { liste.add(res1.getString(2)+": "+res1.getString(3)+" "+res1.getString(4));} } 
			catch (SQLException e) { e.printStackTrace();}
			listePat.setItems(liste);
		}
	}
	
	private void listeMedecins() {
		if(listeMed!=null) {
			ObservableList<String> liste=FXCollections.observableArrayList(); 
			ResultSet res1=SQLMethods.select("SELECT m.id, first_name,last_name,address,tel,email,libelle as speciality,m.code "
					+ "from medecin m,specialtie y where m.speciality=y.id");
			try { while (res1.next()) { liste.add(res1.getString(8)+": "+res1.getString(3)+" "+res1.getString(4));} } 
			catch (SQLException e) { e.printStackTrace();}
			listeMed.setItems(liste);	
		}
	}
	
    private void demandeTest() {
		if(demandeTest!=null) { 
			testDemande.setCellValueFactory(new PropertyValueFactory<Test,String>("test"));
			aliasDemande.setCellValueFactory(new PropertyValueFactory<Test,String>("alias"));
			categorieDemande.setCellValueFactory(new PropertyValueFactory<Test,String>("catégorie"));
			prixDemande.setCellValueFactory(new PropertyValueFactory<Test,Float>("prix"));
			typeEchantillonDemande.setCellValueFactory(new PropertyValueFactory<Test,String>("type_echantillon"));
			typeRecipientDemande.setCellValueFactory(new PropertyValueFactory<Test,String>("type_recipient"));
			demandeTest.setItems(listeDemandeTests);
			if(medecin!=null) {
				if(medecin.getNom()!=null) { labelMedecin.setText(" Dr "+medecin.getNom()+" "+medecin.getPrenom()); }
			}else {labelMedecin.setText(" Aucun médecin sélectioné.");}
			if(patient.getNom()!=null) { labelPatient.setText(" "+patient.getNom()+" "+patient.getPrenom()); }
			if(prixTotale!=null) {
				for (Test test : listeDemandeTests) {prixtot=prixtot+test.getPrix(); }
				prixTotale.setText(" "+prixtot);
			}
		}
	}
    
    private void SuivantPatient() {
    	try {
    		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/DemandeTestMedecin.fxml"));
    		ObservableList<Node> childrens =Content.getChildren();
    		Content.getChildren().removeAll(childrens);
    		Content.setCenter(p);
    	}catch(Exception e) {e.printStackTrace();}
    }
    
    private void SuivantMedecin() {
    	try {
    		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/DemandeTestEchantillon.fxml"));
    		ObservableList<Node> childrens =Content.getChildren();
    		Content.getChildren().removeAll(childrens);
    		Content.setCenter(p);
    	}catch(Exception e) {e.printStackTrace();}
    }
    
    private void SuivantTransaction() {
    	int numOrdre=0;
    	Alert a=new Alert(Alert.AlertType.INFORMATION);
		java.util.Date dt = new java.util.Date();
		java.text.SimpleDateFormat sdf =  new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String currentTime = sdf.format(dt);	
		String priorite="";
		if(Normal.isSelected()){priorite="Normal"; }else{priorite="Urgent";}
		String transfert_donnees="non";
		if(oui.isSelected()) transfert_donnees="oui";
		if(medecin!=null) {				
			boolean resultat =SQLMethods.RunSqlCom("INSERT INTO demande_test(idPatient,idMedecin,prixTotale,priorite,date,"
					+ "status,transfert_donnees,responsable) VALUES ("+patient.getId()+","+medecin.getId()+","+prixTotale.getText()+",'"
					+priorite+"','"+currentTime+"','En cours','"+transfert_donnees+"',"+Connexion.userAuth.getId()+")");
			if(resultat) {
				ResultSet res1=SQLMethods.select("SELECT * from demande_test where idPatient="+patient.getId()
				+" and idMedecin="+medecin.getId()+" and prixTotale="+prixTotale.getText()+" and status='En cours'");
				try {while (res1.next()) { numOrdre=res1.getInt(1);} 
				}catch (SQLException e) { e.printStackTrace();}
				for (Test test : listeDemandeTests) {
					ResultSet res=SQLMethods.select("SELECT * from test where alias='"+test.getAlias()+"' and test='"+test.getTest()+"'");
					int idTest=0;
					try {while (res.next()) { idTest=res.getInt(1);} 
					}catch (SQLException e) { e.printStackTrace();}
					resultat=SQLMethods.RunSqlCom("INSERT INTO liststests(idDemandeTests, idTest) VALUES ("+numOrdre+","+idTest+")");
				}
			}							
		}else {
			boolean resultat =SQLMethods.RunSqlCom("INSERT INTO demande_test(idPatient,idMedecin,prixTotale,priorite,date,"
					+ "status,transfert_donnees,responsable) VALUES ("+patient.getId()+",null,"+prixTotale.getText()+",'"
					+priorite+"','"+currentTime+ "','En cours','"+transfert_donnees+"',"+Connexion.userAuth.getId()+")");
			if(resultat) {
				ResultSet res1=SQLMethods.select("SELECT * from demande_test where idPatient="+patient.getId()
				+" and idMedecin is null and prixTotale="+prixTotale.getText()+" and status='En cours'");

				try {while (res1.next()) { numOrdre=res1.getInt(1);} 
				}catch (SQLException e) { e.printStackTrace();}
				for (Test test : listeDemandeTests) {
					ResultSet res=SQLMethods.select("SELECT * from test where alias='"+test.getAlias()+"' and test='"+test.getTest()+"'");
					int idTest=0;
					try {while (res.next()) { idTest=res.getInt(1);} 
					}catch (SQLException e) { e.printStackTrace();}
					resultat=SQLMethods.RunSqlCom("INSERT INTO liststests(idDemandeTests, idTest) VALUES ("+numOrdre+","+idTest+")");
				}
			}	
		}
		
		//créer un code à barre pour chaque test
		try { BarcodesofTests(numOrdre,patient.getNom()+" "+patient.getPrenom()+" "+patient.getGenre(),patient.getDate_nais(),patient.getId());} 
		catch (Exception e1) { e1.printStackTrace();}
		for (Test test : listeDemandeTests) {
			ResultSet res=SQLMethods.select("SELECT * from test where alias='"+test.getAlias()+"' and test='"+test.getTest()+"'");
			int idTest=0;
			try {while (res.next()) { idTest=res.getInt(1);} 
			}catch (SQLException e) { e.printStackTrace();}
			if(idTest!=0) {
				try { BarcodesofTests(numOrdre,patient.getNom()+" "+patient.getPrenom()+" "+patient.getGenre(),patient.getDate_nais(),test);} 
				catch (Exception e1) { e1.printStackTrace();}
			}
		}
		
		a.setContentText("La demande est ajoutée, Les codes à barres sont crées et l'impression a démarée.");
        a.show();
        a.setOnCloseRequest(e->{
        	try {
        		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/DemandeTestListeTests.fxml"));
				ObservableList<Node> childrens = BorderContentDemandeTest.getChildren();
				Content.getChildren().removeAll(childrens);
				Content.setCenter(p);
        	}catch(Exception ex) {}
        });
        patient=null;medecin=null;
    }
    
    private void SuivantTest() {
    	try {
    		listeDemandeTests=FXCollections.observableArrayList();
    		listeDemandeTests.addAll(listeTests);
    		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/DemandeTestTransaction.fxml"));
    		ObservableList<Node> childrens =Content.getChildren();
    		Content.getChildren().removeAll(childrens);
    		Content.setCenter(p);
    	}catch(Exception e) {e.printStackTrace();}
    }
    
    private void PrecedentMedecin() {
    	try {
    		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/DemandeTestPatient.fxml"));
			ObservableList<Node> childrens =Content.getChildren();
			Content.getChildren().removeAll(childrens);
			Content.setCenter(p);
    	}catch(Exception e) {e.printStackTrace();}
    }
     
    private void PrecedentTest() {
    	try {
    		listeDemandeTests=FXCollections.observableArrayList();
			listeDemandeTests.addAll(listeTests);
			BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/DemandeTestMedecin.fxml"));
			ObservableList<Node> childrens =Content.getChildren();
			Content.getChildren().removeAll(childrens);
			Content.setCenter(p);
    	}catch(Exception e) {e.printStackTrace();}
    }
    
    private void PrecedentTransaction() {
    	try {
    		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/DemandeTestEchantillon.fxml"));
			ObservableList<Node> childrens =Content.getChildren();
			Content.getChildren().removeAll(childrens);
    	}catch(Exception e) {e.printStackTrace();}
    }
    
    /*private void createBarcode(int numOrdre,String nomEtPrenom,String nais,Test test) throws Exception{
		//Creation barcode
    	String OrdreS="",testS="";
		Linear barcode = new Linear();
		barcode.setType(Linear.CODE128B);
		if(numOrdre<10)  OrdreS="00000"+numOrdre;
        else if(numOrdre<100)    OrdreS="0000"+numOrdre;
        else if(numOrdre<1000)   OrdreS="000"+numOrdre;
        else if(numOrdre<10000)  OrdreS="00"+numOrdre;
		else if(numOrdre<100000) OrdreS="0"+numOrdre;
		else                     OrdreS=""+numOrdre;
		
		if(test.getId()<10)          testS="00000"+test.getId();
        else if(test.getId()<100)    testS="0000"+test.getId();
        else if(test.getId()<1000)   testS="000"+test.getId();
        else if(test.getId()<10000)  testS="00"+test.getId();
		else if(test.getId()<100000) testS="0"+test.getId();
		else                     testS=""+test.getId();
		barcode.setData(testS+""+OrdreS);
		barcode.setN(11.0f);
		barcode.renderBarcode("F:\\barcode\\tests\\"+nomEtPrenom+"-"+testS+"-"+OrdreS+".png");
	}*/
    
    public void BarcodesofTests(int numOrdre,String nomEtPrenom,String nais,Test test) {
    	BufferedImage img = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = img.createGraphics();
        Font font = new Font("Arial", Font.BOLD, 10);
        g2d.setFont(font);g2d.dispose();
        addProprities(g2d);
        
        int width =168;
        FontMetrics fm = g2d.getFontMetrics();
        img = new BufferedImage(width,47, BufferedImage.TYPE_INT_ARGB);
        topImageTest(g2d,img,fm,font,width,test.getCatégorie(),numOrdre);
        
        img = new BufferedImage(width,20, BufferedImage.TYPE_INT_ARGB);
        buttomImageTest(g2d,img,fm,font,width,test.getAlias(),numOrdre);
        
        //Creation barcode
    	String OrdreS="",testS="";
		Linear barcode = new Linear();
		barcode.setType(Linear.CODE128B);
		if(numOrdre<10)  OrdreS="00000"+numOrdre;
        else if(numOrdre<100)    OrdreS="0000"+numOrdre;
        else if(numOrdre<1000)   OrdreS="000"+numOrdre;
        else if(numOrdre<10000)  OrdreS="00"+numOrdre;
		else if(numOrdre<100000) OrdreS="0"+numOrdre;
		else                     OrdreS=""+numOrdre;
		
		if(test.getId()<10)          testS="00000"+test.getId();
        else if(test.getId()<100)    testS="0000"+test.getId();
        else if(test.getId()<1000)   testS="000"+test.getId();
        else if(test.getId()<10000)  testS="00"+test.getId();
		else if(test.getId()<100000) testS="0"+test.getId();
		else                     testS=""+test.getId();
		
        try { createBarcode(testS+""+OrdreS);}
		catch (Exception e) { e.printStackTrace();e.getCause();}
        
        List<String> l=new ArrayList<String>();
        l.add("F:\\barcode\\tests\\Top"+numOrdre+".png");
        l.add("F:\\barcode\\tests\\"+testS+""+OrdreS+".png");
        l.add("F:\\barcode\\tests\\Buttom"+numOrdre+".png");
        mergeFiles(l,"F:\\barcode\\tests\\"+patient.getNum_file()+"-"+test.getId()+".png");
        //supprimer les images top et buttom
        
        try{
        	File file = new File("F:\\barcode\\tests\\Top"+numOrdre+".png");
        	if(!file.delete()){ System.out.println("Opération de suppression echouée"); }
        	
        	File file1 = new File("F:\\barcode\\tests\\Buttom"+numOrdre+".png");
        	if(!file1.delete()){ System.out.println("Opération de suppression echouée"); }
        	
        	File file2 = new File("F:\\barcode\\tests\\"+testS+""+OrdreS+".png");
        	if(!file2.delete()){ System.out.println("Opération de suppression echouée"); }
        	
        }catch(Exception e){ e.printStackTrace(); }
    }
    
    public void BarcodesofTests(int numOrdre,String nomEtPrenom,String nais,int idP) {
    	BufferedImage img = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = img.createGraphics();
        Font font = new Font("Arial", Font.BOLD, 10);
        g2d.setFont(font);g2d.dispose();
        addProprities(g2d);
        
        int width =168;String barcode="";
        FontMetrics fm = g2d.getFontMetrics();
        img = new BufferedImage(width,47, BufferedImage.TYPE_INT_ARGB);
        topImagePatient(g2d,img,fm,font,width,numOrdre);
        
        img = new BufferedImage(width,20, BufferedImage.TYPE_INT_ARGB);
        buttomImagePatient(g2d,img,fm,font,width,numOrdre);
        
        ResultSet p=SQLMethods.select("select * from patient where id="+idP);
		try {
			while (p.next()) {  barcode=p.getString(17); }
		} catch (SQLException e) { e.printStackTrace();}
        
        List<String> l=new ArrayList<String>();
        l.add("F:\\barcode\\tests\\Top"+numOrdre+".png");
        l.add("F:\\barcode\\patients\\"+barcode+"");
        l.add("F:\\barcode\\tests\\Buttom"+numOrdre+".png");
        mergeFiles(l,"F:\\barcode\\tests\\"+patient.getNum_file()+".png");
        //supprimer les images top et buttom
        
        try{
        	File file = new File("F:\\barcode\\tests\\Top"+numOrdre+".png");
        	if(!file.delete()){ System.out.println("Opération de suppression echouée"); }
        	
        	File file1 = new File("F:\\barcode\\tests\\Buttom"+numOrdre+".png");
        	if(!file1.delete()){ System.out.println("Opération de suppression echouée"); }
        	
        }catch(Exception e){ e.printStackTrace(); }
    }
    
    static void mergeFiles(List<String> files, String fileName) {
        int heightTotal = 0, maxWidth = 100;
        List<BufferedImage> images = new ArrayList<>();
        try {
            for (String file : files) { BufferedImage image=ImageIO.read(new File(file));images.add(image); }
            for (BufferedImage bufferedImage : images) {
                heightTotal += bufferedImage.getHeight();
                if (bufferedImage.getWidth() > maxWidth) {  maxWidth = bufferedImage.getWidth(); }
            }
            int heightCurr = 0;
            BufferedImage concatImage = new BufferedImage(maxWidth, heightTotal, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = concatImage.createGraphics();
            for (BufferedImage bufferedImage : images) {
                g2d.drawImage(bufferedImage, 0, heightCurr, null); heightCurr += bufferedImage.getHeight();
            }
            File compressedImageFile = new File(fileName);
            FileOutputStream outputStream = new FileOutputStream(compressedImageFile);
            float imageQuality = 0.7f;
            Iterator<ImageWriter> imageWriters = ImageIO.getImageWritersByFormatName("png");
            if (!imageWriters.hasNext()) throw new IllegalStateException("Writers Not Found!!");
            ImageWriter imageWriter = imageWriters.next();
            ImageOutputStream imageOutputStream = ImageIO.createImageOutputStream(outputStream);
            imageWriter.setOutput(imageOutputStream);
            ImageWriteParam imageWriteParam = imageWriter.getDefaultWriteParam();
            //Set the compress quality metrics
            imageWriteParam.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
            imageWriteParam.setCompressionQuality(imageQuality);
            //Created image
            imageWriter.write(null, new IIOImage(concatImage, null, null), imageWriteParam);
            // close all streams
            outputStream.close();
            imageOutputStream.close(); imageWriter.dispose();
        }catch (IOException e) {
            System.err.println("Error while merging files :::"+e);
            throw new RuntimeException(e);
        }
    }
    
    private static void createBarcode(String code) throws Exception{
		Linear barcode = new Linear();
		barcode.setType(Linear.CODE128);
		barcode.setUOM(Linear.UOM_PIXEL);
		barcode.setY(35); barcode.setX(0);
		barcode.setData(code);
		barcode.setBarcodeWidth(169);//168
		barcode.setBarcodeHeight(58);
		barcode.renderBarcode("F:\\barcode\\tests\\"+code+".png");
	}
    
    private static void topImagePatient(Graphics2D g2d,BufferedImage img,FontMetrics fm,Font font,int width,int numOrdre) {
		g2d = img.createGraphics();
        g2d.setFont(font);
        fm = g2d.getFontMetrics();
        g2d.setColor(Color.white);
		g2d.fillRect(0, 0, width, 47);
        g2d.setColor(Color.BLACK);
		g2d.drawString("Numéro d'ordre: "+numOrdre, 15,15);
        g2d.drawString(patient.getNom()+" "+patient.getPrenom(), 15, 25);
        g2d.drawString("Age: "+patient.getDate_nais(), 15,35);
        DateFormat format = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss "); Date date = new Date();
        g2d.drawString("Le: "+format.format(date), 15, 45);
        g2d.dispose();
        try { ImageIO.write(img, "png", new File("F:\\barcode\\tests\\Top"+numOrdre+".png")); } 
        catch (IOException ex) {  ex.printStackTrace(); }
	}
    
    private static void topImageTest(Graphics2D g2d,BufferedImage img,FontMetrics fm,Font font,int width,
    		String categorie,int numOrdre) {
		g2d = img.createGraphics();
        g2d.setFont(font);
        fm = g2d.getFontMetrics();
        g2d.setColor(Color.white);
		g2d.fillRect(0, 0, width, 47);
        g2d.setColor(Color.BLACK);
		g2d.drawString(categorie, 15,15);
		DateFormat format = new SimpleDateFormat("dd-MM-yyyy"); Date date = new Date();
        g2d.drawString("Le: "+format.format(date),15,25);
        g2d.drawString(patient.getNom()+" "+patient.getPrenom()+""+patient.getDate_nais(), 15, 35);
        g2d.dispose();
        try { ImageIO.write(img, "png", new File("F:\\barcode\\tests\\Top"+numOrdre+".png")); } 
        catch (IOException ex) {  ex.printStackTrace(); }
	}
    
	private static void buttomImagePatient(Graphics2D g2d,BufferedImage img,FontMetrics fm,Font font,int width,int numOrdre){
		
		ResultSet demande=SQLMethods.select("select * from demande_test where id="+numOrdre);
		float prix=0;
		try {
			while (demande.next()) {  prix=demande.getFloat(4); }
		} catch (SQLException e) { e.printStackTrace();}
		
		g2d = img.createGraphics();
        g2d.setFont(font);
        fm = g2d.getFontMetrics();
        g2d.setColor(Color.white);
		g2d.fillRect(0, 0, width,20);
        g2d.setColor(Color.BLACK);
		g2d.drawString("Total: "+prix, 15,8);
        g2d.drawString("Payé: "+prix, 100, 8);
        g2d.drawString("Reste: 0.00", 15,17);
        g2d.dispose();
        try { ImageIO.write(img, "png", new File("F:\\barcode\\tests\\Buttom"+numOrdre+".png")); } 
        catch (IOException ex) {  ex.printStackTrace(); }
	}
	
	private static void buttomImageTest(Graphics2D g2d,BufferedImage img,FontMetrics fm,Font font,int width,String alias,int numOrdre){
		g2d = img.createGraphics();
        g2d.setFont(font);
        fm = g2d.getFontMetrics();
        g2d.setColor(Color.white);
		g2d.fillRect(0, 0, width,20);
        g2d.setColor(Color.BLACK);
		g2d.drawString(alias+"", 80,8);
        g2d.dispose();
        try { ImageIO.write(img, "png", new File("F:\\barcode\\tests\\Buttom"+numOrdre+".png")); } 
        catch (IOException ex) {  ex.printStackTrace(); }
	}
	
	private static void addProprities(Graphics2D g2d) {
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_QUALITY);
        g2d.setRenderingHint(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_ENABLE);
        g2d.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2d.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
	}
}