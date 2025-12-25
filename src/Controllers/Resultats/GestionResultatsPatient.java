package Controllers.Resultats;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.*;

import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;

import Models.Patient;
import Models.Resultat;
import Models.SQLMethods;
import Models.Test;
import javafx.collections.*;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Callback;

public class GestionResultatsPatient implements Initializable{
	@FXML private BorderPane BorderContent;
	@FXML private TextField recherche;
	@FXML private Button valider,exporter;
    @FXML private Label result,nomPatient,prenomPatient,genre,dateNaiss;
    @FXML private TableView<Resultat> Resultat;
    @FXML private TableColumn<Resultat, Integer> idResult;
    @FXML private TableColumn<Resultat, String> medecin,test,unite,val_references,resultats,date;
    @FXML private TableColumn couleur,select;
    
    private ObservableList<Resultat> listeResults=FXCollections.observableArrayList();
    
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) { 
		int id=GestionResultats.selectedResult.getIdResult();
		int idPatient=0;
		ResultSet r=SQLMethods.select("SELECT * FROM patient where id in "
				+ "(SELECT idPatient from demande_test where id in "
				+ "(select idDemandeTests from liststests where id in "
				+ "(select idListsTests from resultat where id="+id+")))");
		try {
			while (r.next()) {
				nomPatient.setText(r.getString(3));
				prenomPatient.setText(r.getString(4));
				genre.setText(r.getString(8));
				dateNaiss.setText(r.getString(7));
				idPatient=r.getInt(1);
			}
		} catch (SQLException e) { e.printStackTrace();}
		
		result.setText("");
		if(Resultat!=null) { 
			ObservableList<Resultat> listeResultats=FXCollections.observableArrayList();  
			ResultSet res=SQLMethods.select("SELECT r.id,test,libelle,resultat,r.date,valide,valeur_references,pat.first_name,"
					+ "pat.last_name,med.first_name,med.last_name FROM resultat r,liststests l,test t,unite u,demande_test d,patient pat,medecin med WHERE "
					+ "r.idListsTests=l.id and l.idTest=t.id and u.id=t.unite and d.id=l.idDemandeTests and pat.id=d.idPatient "
					+ "and idPatient= "+idPatient+" and med.id=d.idMedecin");
			try {
				while (res.next()) {
					String col = null;
					switch(res.getString(6)){ case "oui": col="green"; break;case "non": col="blue"; break; }
					listeResultats.add(new Resultat(res.getInt(1),res.getString(8)+" "+res.getString(9),
							res.getString(10)+" "+res.getString(11),res.getString(2),res.getString(3),
							res.getFloat(4),res.getString(5),col,res.getString(7),res.getString(6)));
				}
			} catch (SQLException e) { e.printStackTrace();}
			
			res=SQLMethods.select("SELECT r.id,test,libelle,resultat,r.date,valide,valeur_references,pat.first_name,"
					+ "pat.last_name FROM resultat r,liststests l,test t,unite u,demande_test d,patient pat WHERE "
					+ "r.idListsTests=l.id and l.idTest=t.id and u.id=t.unite and d.id=l.idDemandeTests and "
					+ "pat.id=d.idPatient and idPatient= "+idPatient+" and d.idMedecin is null");
			
			try {
				while (res.next()) {
					String col = null;
					switch(res.getString(6)){ case "oui": col="green"; break;case "non": col="blue"; break; }
					listeResultats.add( new Resultat(res.getInt(1),res.getString(8)+" "+res.getString(9),"Aucun médecin",res.getString(2),res.getString(3),
							res.getFloat(4),res.getString(5),col,res.getString(7),res.getString(6)));
				}
			} catch (SQLException e) { e.printStackTrace();}
			    
			idResult.setCellValueFactory(new PropertyValueFactory<Resultat,Integer>("idResult"));
			medecin.setCellValueFactory(new PropertyValueFactory<Resultat,String>("medecin"));
			test.setCellValueFactory(new PropertyValueFactory<Resultat,String>("test"));
			unite.setCellValueFactory(new PropertyValueFactory<Resultat,String>("unite"));
			val_references.setCellValueFactory(new PropertyValueFactory<Resultat,String>("valeur_references"));
			resultats.setCellValueFactory(new PropertyValueFactory<Resultat,String>("resultats"));
			date.setCellValueFactory(new PropertyValueFactory<Resultat,String>("date"));
			Callback<TableColumn<Resultat, String>,TableCell<Resultat, String>> cellFactory=(param)->{
				final TableCell<Resultat, String> cell=new TableCell<Resultat, String>(){
					@Override
			        public void updateItem(String item, boolean empty) {
						super.updateItem(item, empty);
						if(empty) { setGraphic(null);setText(null); }
						else { 
			        		final HBox detailsButton=new HBox(); 
			        		detailsButton.setMaxWidth(20);
			        		detailsButton.setMaxHeight(20);
			        		Resultat Resultat=getTableView().getItems().get(getIndex());
			        		detailsButton.setStyle("-fx-background-color: "+Resultat.getCouleur()+"; ");
			    		    setGraphic(detailsButton);
			    		    setText(null);
			            }
			        }
		         };
		         return cell;
			};	
			couleur.setCellFactory(cellFactory);
			
			cellFactory=(param)->{
				final TableCell<Resultat, String> cellule=new TableCell<Resultat, String>(){
					@Override
			        public void updateItem(String item, boolean empty) {
						super.updateItem(item, empty);
						if(empty) {  setGraphic(null);setText(null); }
						else { 
							final CheckBox modifier=new CheckBox(); 
			        		modifier.setOnAction(event->{
			        			Resultat r=getTableView().getItems().get(getIndex());
			        			modifier.setId(r.getIdResult()+"");
			        			if(modifier.isSelected()) {listeResults.add(r);}
			        			else {listeResults.remove(r);}
			    	    	});		
			    		    setGraphic(modifier);
			    		    setText(null);
			            }
			        }
		         };
		         return cellule;
			};
		    select.setCellFactory(cellFactory);   
 
		    FilteredList<Resultat> filteredData = new FilteredList<>(listeResultats, b -> true);
			recherche.textProperty().addListener((observable, oldValue, newValue) -> {
				filteredData.setPredicate(resultatTest -> {									
					if (newValue == null || newValue.isEmpty()) { return true; }
					String lowerCaseFilter = newValue.toLowerCase();
					if (resultatTest.getTest().toLowerCase().indexOf(lowerCaseFilter) != -1 ) { return true; }
					else if (resultatTest.getDate().toLowerCase().indexOf(lowerCaseFilter) != -1) { return true; }
					else if(resultatTest.getMedecin().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
					else if(resultatTest.getValeur_references().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
					else if(resultatTest.getUnite().toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
					else if(resultatTest.getValide().toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
					else if((resultatTest.getResultats()+"").toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
					else if((resultatTest.getIdResult()+"").toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
					else  return false; // Does not match.
				});
			});
			SortedList<Resultat> sortedData = new SortedList<>(filteredData);
			sortedData.comparatorProperty().bind(Resultat.comparatorProperty());
			Resultat.setItems(sortedData); 
		    
		}
	}
	
	@FXML public void exporter(final ActionEvent actionEvent) throws IOException { 
		/*for (Iterator iterator = listeResults.iterator(); iterator.hasNext();) {
			Resultat resultat = (Resultat) iterator.next();
			if(resultat.getValide().equals("oui")) {
				result.setText("exportation en cours");
			}else {
				result.setText(" Résultat est non valide, vous deviez d'abord valider la résultat");
			}
		}*/
		BorderPane Pane = FXMLLoader.load(getClass().getResource("/Interfaces/ExhangeDeDonnees.fxml"));
	    BorderContent.setCenter(Pane);
	}
	
	@FXML public void back(final ActionEvent actionEvent) throws IOException { 
		BorderPane Pane = FXMLLoader.load(getClass().getResource("/Interfaces/GestionResultats.fxml"));
	    BorderContent.setCenter(Pane);
	}
	
	@FXML public void valider(final ActionEvent actionEvent) throws IOException { 
		Alert alert = new Alert(AlertType.CONFIRMATION);
		Stage stage = (Stage) valider.getScene().getWindow();
		alert.initOwner(stage);
		alert.initModality(Modality.WINDOW_MODAL);
		alert.setTitle("Validation des résultats");
		alert.setHeaderText("Validation");
		alert.setContentText("Êtes-vous sûr de vouloir valider ce résultat ?");
		//boolean validation[]=new boolean[listeResults.size()];int i=0;
		Optional<ButtonType> resultButton = alert.showAndWait();
		if(!resultButton.isPresent() || resultButton.get() != ButtonType.OK) {result.setText("Validation Annulée");}
		else {
			for (Iterator iterator = listeResults.iterator(); iterator.hasNext();) {
				Resultat resultat = (Resultat) iterator.next();
				if(!resultat.getValide().equals("oui")) { 
					SQLMethods.RunSqlCom("UPDATE resultat SET valide='oui' WHERE id="+resultat.getIdResult());
					result.setText("Validation terminée");
					ResultSet res=SQLMethods.select("select * from resultat WHERE id="+resultat.getIdResult());
					try {
						int i=0,j=0;	
						while (res.next()){
							SQLMethods.RunSqlCom("UPDATE liststests SET valide_list='oui' WHERE id="+res.getInt(2));
							ResultSet res2=SQLMethods.select("select * from liststests WHERE id="+res.getInt(2));
							while (res2.next()){
								ResultSet resValide=SQLMethods.select("select count(*) from liststests WHERE valide_list='oui'"
										+ " and idDemandeTests="+res2.getInt(2));
								ResultSet resNonValide=SQLMethods.select("select count(*) from liststests WHERE valide_list='non'"
										+ " and idDemandeTests="+res2.getInt(2));
								i=0;j=0;
								while (resValide.next()){i++;}
								while (resNonValide.next()){j++;}
								if(i==j) { SQLMethods.RunSqlCom("UPDATE demande_test SET status='Valide' WHERE id="+res2.getInt(2)); }
							}
						}
					}catch(Exception e) { e.printStackTrace(); }
				}
			}
		}
	}
}