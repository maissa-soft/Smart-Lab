package Controllers.Medecins;

import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

import Models.*;
import javafx.collections.*;
import javafx.collections.transformation.*;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import javafx.util.Callback;

//programmateur Sekhri Roumeissa ^-^ tel: 0657693945
public class ListeMedecins implements Initializable{
	
	@FXML private BorderPane Content;
	
	@FXML private TableView<Medecin> tableMed;
	@FXML private TableColumn<Medecin, String> id,nom,prenom,spesiality,tel,email;
    @FXML private TableColumn<Medecin, Integer> adresse ;
    //@FXML private TableColumn details ;
    @FXML private TextField recherche;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		ObservableList<Medecin> dataPat=FXCollections.observableArrayList();       
		ResultSet res=SQLMethods.select("SELECT m.id, first_name,last_name,address,tel,email,libelle as speciality,m.code "
				+ "from medecin m,specialtie y where m.speciality=y.id");
		try {
			while (res.next()) {
				if(res.getString(5)==null) {
					dataPat.add( new Medecin(res.getInt(1),res.getString(2),res.getString(3),res.getString(4),"/",
							res.getString(6),res.getString(7),res.getString(8)));
				}else if(res.getString(6)==null) {
					dataPat.add( new Medecin(res.getInt(1),res.getString(2),res.getString(3),res.getString(4),
							res.getString(5),"/",res.getString(7),res.getString(8)));
				}else if((res.getString(5)==null)&&(res.getString(6)==null)){
					dataPat.add( new Medecin(res.getInt(1),res.getString(2),res.getString(3),res.getString(4),"/",
							"/",res.getString(7),res.getString(8)));
				}else {
					dataPat.add( new Medecin(res.getInt(1),res.getString(2),res.getString(3),res.getString(4),res.getString(5),
							res.getString(6),res.getString(7),res.getString(8)));
				}
			}
		} catch (SQLException e) { e.printStackTrace();}
		id.setCellValueFactory(new PropertyValueFactory<Medecin,String>("code"));
		nom.setCellValueFactory(new PropertyValueFactory<Medecin,String>("nom"));
		prenom.setCellValueFactory(new PropertyValueFactory<Medecin,String>("prenom"));
		spesiality.setCellValueFactory(new PropertyValueFactory<Medecin,String>("speciality"));
		email.setCellValueFactory(new PropertyValueFactory<Medecin,String>("email"));
		tel.setCellValueFactory(new PropertyValueFactory<Medecin,String>("tel"));
		adresse.setCellValueFactory(new PropertyValueFactory<Medecin,Integer>("adresse"));
		
		/*Callback<TableColumn<Medecin, String>,TableCell<Medecin, String>> cellFactory=(param)->{
			final TableCell<Medecin, String> cell=new TableCell<Medecin, String>(){
				@Override
		        public void updateItem(String item, boolean empty) {
					super.updateItem(item, empty);
					if(empty) { 
						setGraphic(null);setText(null); 
		        	}else { 
		        		final Button detailsButton=new Button("Plus de détails"); 
		    	    	detailsButton.setOnAction(event->{
		    		    	Medecin p=getTableView().getItems().get(getIndex());
		    			    Alert a=new Alert(Alert.AlertType.INFORMATION);
		    		        a.setContentText(p.getCode()+":"+p.getNom()+" "+p.getPrenom());
		    		        a.show();
		    	    	});
		    		    setGraphic(detailsButton);
		    		    setText(null);
		            }
		        }
	         };
	         return cell;
		};
	    details.setCellFactory(cellFactory);*/
		//details.setText("Voir Détails");
		//tableMedecin.setItems(dataPat);
		
		FilteredList<Medecin> filteredData = new FilteredList<>(dataPat, b -> true);
        recherche.textProperty().addListener((observable, oldValue, newValue) -> {
			filteredData.setPredicate(Medecine -> {				
				if (newValue == null || newValue.isEmpty()) { return true; }
				String lowerCaseFilter = newValue.toLowerCase();
				if (Medecine.getNom().toLowerCase().indexOf(lowerCaseFilter) != -1 ) { return true; }
				else if (Medecine.getPrenom().toLowerCase().indexOf(lowerCaseFilter) != -1) { return true; }
				else if(Medecine.getAdresse().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
				else if(Medecine.getCode().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
				else if((Medecine.getEmail()+"").toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
				else if(Medecine.getSpeciality().toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
				else if((Medecine.getTel()+"").toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
				else  return false; // Does not match.
			});
		});
		SortedList<Medecin> sortedData = new SortedList<>(filteredData);
		sortedData.comparatorProperty().bind(tableMed.comparatorProperty());
		
		tableMed.setItems(sortedData);
	}
	@FXML public void nouveauMed(final ActionEvent actionEvent) throws IOException {
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionMedecinsAjouter.fxml"));
		//NouveauMed.setStyle("-fx-background-color: #9ab4e2;");
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
	}
	
	@FXML public void ancientMed(final ActionEvent actionEvent) throws IOException {
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionMedecinsChercher.fxml"));
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
	}
	
	@FXML public void listeMed(final ActionEvent actionEvent) throws IOException {
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionMedecinsListe.fxml"));
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
	}
}