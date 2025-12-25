package Controllers.Equipements;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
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

public class ListeEquipements implements Initializable{
	
	@FXML private BorderPane Content;
	
	@FXML private TableView<Equipement> tableEquip;
	@FXML private TableColumn<Equipement, String> num_serie,nom,modele,active,description,dateAchat,fabricant;
    @FXML private TableColumn details ;

    @FXML private TextField recherche;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		ObservableList<Equipement> dataPat=FXCollections.observableArrayList();       
		ResultSet res=SQLMethods.select("SELECT id,nom,modele,num_serie,description,active,dateAchat,fabricant from Equipement ORDER BY nom");
		try {while (res.next()) { dataPat.add(new Equipement(res.getInt(1),res.getString(2),res.getString(3),res.getString(4),
				res.getString(5),res.getString(6),res.getString(7),res.getString(8)));}}		
		catch (SQLException e) { e.printStackTrace();}
		num_serie.setCellValueFactory(new PropertyValueFactory<Equipement,String>("num_serie"));
		nom.setCellValueFactory(new PropertyValueFactory<Equipement,String>("nom"));
		modele.setCellValueFactory(new PropertyValueFactory<Equipement,String>("modele"));
		active.setCellValueFactory(new PropertyValueFactory<Equipement,String>("active"));
		dateAchat.setCellValueFactory(new PropertyValueFactory<Equipement,String>("dateAchat"));
		description.setCellValueFactory(new PropertyValueFactory<Equipement,String>("description"));
		fabricant.setCellValueFactory(new PropertyValueFactory<Equipement,String>("fabricant"));
		
		Callback<TableColumn<Equipement, String>,TableCell<Equipement, String>> cellFactory=(param)->{
			final TableCell<Equipement, String> cell=new TableCell<Equipement, String>(){
				@Override
		        public void updateItem(String item, boolean empty) {
					super.updateItem(item, empty);
					if(empty) { 
						setGraphic(null);setText(null); 
		        	}else { 
		        		final Button detailsButton=new Button("Plus de détails"); 
		    	    	detailsButton.setOnAction(event->{
		    		    	Equipement p=getTableView().getItems().get(getIndex());
		    			    Alert a=new Alert(Alert.AlertType.INFORMATION);
		    		        a.setContentText(p.getNom()+":"+p.getNom()+" "+p.getModele());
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
	    tableEquip.setVisible(true);
        FilteredList<Equipement> filteredData = new FilteredList<>(dataPat, b -> true);
        recherche.textProperty().addListener((observable, oldValue, newValue) -> {
			filteredData.setPredicate(Equipemente -> {
				if (newValue == null || newValue.isEmpty()) { return true; }
				String lowerCaseFilter = newValue.toLowerCase();
				if (Equipemente.getNom().toLowerCase().indexOf(lowerCaseFilter) != -1 ) { return true; }
				else if (Equipemente.getModele().toLowerCase().indexOf(lowerCaseFilter) != -1) { return true; }
				else if(Equipemente.getDateAchat().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
				else if(Equipemente.getDescription().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
				else if(Equipemente.getActive().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
				else if(Equipemente.getNum_serie().toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
				else if(Equipemente.getFabricant().toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
				else  return false; // Does not match.
			});
		});
		SortedList<Equipement> sortedData = new SortedList<>(filteredData);
		sortedData.comparatorProperty().bind(tableEquip.comparatorProperty());
		tableEquip.setItems(sortedData);
	}
	
	@FXML public void nouveauEmp(final ActionEvent actionEvent) throws IOException {
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionEquipmentsAjouter.fxml"));
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
	}

	@FXML public void ancientEmp(final ActionEvent actionEvent) throws IOException {
	}

	@FXML public void listeEmp(final ActionEvent actionEvent) throws IOException {
		
	}
}