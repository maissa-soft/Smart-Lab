package Controllers.Categories;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.*;
import Models.*;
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

public class GestionCategories implements Initializable{
	@FXML private BorderPane Content;
	@FXML private Button Ajouter;
	@FXML private TextField recherche;
	
	@FXML private TableView<Categorie> TabCategories;
	@FXML private TableColumn<Categorie, String> categorie;
	@FXML private TableColumn<Categorie, String> description;
	@FXML private TableColumn<Categorie, Integer> id;
    @FXML private TableColumn action ;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) { 
		ObservableList<Categorie> dataPat=FXCollections.observableArrayList();       
		ResultSet res=SQLMethods.select("SELECT * from categorie");
		try {
			// id,String type,String description,String couleur
			while (res.next()) { dataPat.add(new Categorie(res.getInt(1),res.getString(2),res.getString(3)));}
		} catch (SQLException e) { e.printStackTrace();}
		categorie.setCellValueFactory(new PropertyValueFactory<Categorie,String>("nomCategorie"));
		description.setCellValueFactory(new PropertyValueFactory<Categorie,String>("description"));
		id.setCellValueFactory(new PropertyValueFactory<Categorie,Integer>("id"));
		
		Callback<TableColumn<Categorie, String>,TableCell<Categorie, String>> cellFactory=(param)->{
			final TableCell<Categorie, String> cell=new TableCell<Categorie, String>(){
				@Override
		        public void updateItem(String item, boolean empty) {
					super.updateItem(item, empty);
					if(empty) { 
						setGraphic(null);setText(null); 
		        	}else { 
		        		final Button detailsButton=new Button("Plus de détails"); 
		    	    	detailsButton.setOnAction(event->{
		    	    		Categorie p=getTableView().getItems().get(getIndex());
		    			    Alert a=new Alert(Alert.AlertType.INFORMATION);
		    		        a.setContentText(p.getNomCategorie()+": "+p.getDescription());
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
		//tableEchantillon.setItems(dataPat);
	    TabCategories.setVisible(true);
        
        // Wrap the ObservableList in a FilteredList (initially display all data).
        FilteredList<Categorie> filteredData = new FilteredList<>(dataPat, b -> true);
		
		// 2. Set the filter Predicate whenever the filter changes.
        recherche.textProperty().addListener((observable, oldValue, newValue) -> {
			filteredData.setPredicate(Echantillone -> {
				// If filter text is empty, display all persons.
								
				if (newValue == null || newValue.isEmpty()) { return true; }
				
				// Compare first name and last name of every person with filter text.
				String lowerCaseFilter = newValue.toLowerCase();
				// Filter matches Nom,Prenom, ....
				if (Echantillone.getNomCategorie().toLowerCase().indexOf(lowerCaseFilter) != -1 ) { return true; }
				if (Echantillone.getDescription().toLowerCase().indexOf(lowerCaseFilter) != -1 ) { return true; }
				else  return false; // Does not match.
			});
		});
		
		// 3. Wrap the FilteredList in a SortedList. 
		SortedList<Categorie> sortedData = new SortedList<>(filteredData);
		
		// 4. Bind the SortedList comparator to the TableView comparator.
		// 	  Otherwise, sorting the TableView would have no effect.
		sortedData.comparatorProperty().bind(TabCategories.comparatorProperty());
		
		// 5. Add sorted (and filtered) data to the table.
		TabCategories.setItems(sortedData);
	}
	
	@FXML
    public void Tests(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionTests.fxml"));
		Content.setCenter(p);
    }
	
	@FXML public void Ajouter(final ActionEvent actionEvent) throws IOException {		
		Parent root = FXMLLoader.load(getClass().getResource("/Interfaces/AjouterCategorie.fxml"));
		Scene scene = new Scene(root,550,250);
		Stage primaryStage=new Stage();
		primaryStage.setScene(scene);
		primaryStage.centerOnScreen();
		primaryStage.setTitle("Ajouter un nouveau categorie");
		primaryStage.show();
	}
	@FXML public void UniteMesure(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionUnitesMesures.fxml"));
		Content.setCenter(p);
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