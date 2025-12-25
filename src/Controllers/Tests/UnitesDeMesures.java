package Controllers.Tests;

import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

import Models.Unite;
import Models.SQLMethods;
import javafx.beans.InvalidationListener;
import javafx.collections.*;
import javafx.collections.transformation.*;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import javafx.stage.*;
import javafx.util.Callback;

public class UnitesDeMesures implements Initializable{
	@FXML private BorderPane Content;
	
	@FXML private Button Tests;
	@FXML private Button Categories;
	@FXML private Button TypeRecipients;
	@FXML private Button TypeEchantillions;
	@FXML private Button Ajouter;
	
	@FXML private TextField recherche;
	
	@FXML private TableView<Unite> Unites;
	@FXML private TableColumn<Unite, Integer> ordre;
	@FXML private TableColumn<Unite, String> unite;
    @FXML private TableColumn action ;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) { 
		ObservableList<Unite> dataPat=FXCollections.observableArrayList();       
		ResultSet res=SQLMethods.select("SELECT * from unite");
		try {
			while (res.next()) { dataPat.add(new Unite(res.getInt(1),res.getString(2)));}
		} catch (SQLException e) { e.printStackTrace();}
		ordre.setCellValueFactory(new PropertyValueFactory<Unite,Integer>("id"));
		unite.setCellValueFactory(new PropertyValueFactory<Unite,String>("libelle"));
		
		Callback<TableColumn<Unite, String>,TableCell<Unite, String>> cellFactory=(param)->{
			final TableCell<Unite, String> cell=new TableCell<Unite, String>(){
				@Override
		        public void updateItem(String item, boolean empty) {
					super.updateItem(item, empty);
					if(empty) { 
						setGraphic(null);setText(null); 
		        	}else { 
		        		final Button detailsButton=new Button("Plus de détails"); 
		    	    	detailsButton.setOnAction(event->{
		    		    	Unite p=getTableView().getItems().get(getIndex());
		    			    Alert a=new Alert(Alert.AlertType.INFORMATION);
		    		        a.setContentText(p.getLibelle());
		    		        a.show();
		    	    	});
		    		    setGraphic(detailsButton);
		    		    setText(null);
		            }
		        }
	         };
	         return cell;
		};
	    action.setCellFactory(cellFactory);
		//details.setText("Voir Détails");
		//tableUnite.setItems(dataPat);
	    Unites.setVisible(true);
        
        // Wrap the ObservableList in a FilteredList (initially display all data).
        FilteredList<Unite> filteredData = new FilteredList<>(dataPat, b -> true);
		
		// 2. Set the filter Predicate whenever the filter changes.
        recherche.textProperty().addListener((observable, oldValue, newValue) -> {
			filteredData.setPredicate(Unitee -> {
				// If filter text is empty, display all persons.
								
				if (newValue == null || newValue.isEmpty()) { return true; }
				
				// Compare first name and last name of every person with filter text.
				String lowerCaseFilter = newValue.toLowerCase();
				// Filter matches Nom,Prenom, ....
				if (Unitee.getLibelle().toLowerCase().indexOf(lowerCaseFilter) != -1 ) { return true; }
				else  return false; // Does not match.
			});
		});
		
		// 3. Wrap the FilteredList in a SortedList. 
		SortedList<Unite> sortedData = new SortedList<>(filteredData);
		
		// 4. Bind the SortedList comparator to the TableView comparator.
		// 	  Otherwise, sorting the TableView would have no effect.
		sortedData.comparatorProperty().bind(Unites.comparatorProperty());
		
		// 5. Add sorted (and filtered) data to the table.
		Unites.setItems(sortedData);
	}
	
	@FXML
    public void Tests(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionTests.fxml"));
		Content.setCenter(p);
    }
	
	@FXML public void Ajouter(final ActionEvent actionEvent) throws IOException {		
		Parent root = FXMLLoader.load(getClass().getResource("/Interfaces/AjouterUniteMesure.fxml"));
		Scene scene = new Scene(root,500,200);
		Stage primaryStage=new Stage();
		primaryStage.setScene(scene);
		primaryStage.centerOnScreen();
		primaryStage.setTitle("Ajouter une nouvelle unité de mesure");
		primaryStage.show();
	}
	@FXML public void TypeEchantillions(final ActionEvent actionEvent) throws IOException {
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionTypeEchantillons.fxml"));
		Content.setCenter(p);
	}
    @FXML public void TypeRecipients(final ActionEvent actionEvent) throws IOException { 
    	BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionRecipients.fxml"));
		Content.setCenter(p);
    }
    @FXML public void Categories(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionCategories.fxml"));
		Content.setCenter(p);
	}
}