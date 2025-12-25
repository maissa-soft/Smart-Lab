package Controllers.Echantillons;

import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

import Models.TypeEchantillon;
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

public class TypesEchantillons implements Initializable{
	@FXML private BorderPane Content;
	
	@FXML private Button Tests;
	@FXML private Button Categories;
	@FXML private Button TypeRecipients;
	@FXML private Button UniteMesure;
	@FXML private Button Ajouter;
	
	@FXML private TextField recherche;
	
	@FXML private TableView<TypeEchantillon> Echantillons;
	@FXML private TableColumn<TypeEchantillon, String> echantillon;
	@FXML private TableColumn<TypeEchantillon, String> description;
	@FXML private TableColumn<TypeEchantillon, Float> volume;
	@FXML private TableColumn<TypeEchantillon, String> unite;
    @FXML private TableColumn action ;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) { 
		ObservableList<TypeEchantillon> dataPat=FXCollections.observableArrayList();       
		ResultSet res=SQLMethods.select("SELECT t.id,t.nom,t.description,libelle,t.vol_min from typeechantillon t,unite u where u.id=t.unite");
		try {
			//`id`, `nom`, `description`, `unite`, `vol_min`
			while (res.next()) { dataPat.add(new TypeEchantillon(res.getInt(1),res.getString(2),res.getString(3),
					res.getString(4),res.getFloat(5)));}
		} catch (SQLException e) { e.printStackTrace();}
		echantillon.setCellValueFactory(new PropertyValueFactory<TypeEchantillon,String>("nom"));
		description.setCellValueFactory(new PropertyValueFactory<TypeEchantillon,String>("description"));
		volume.setCellValueFactory(new PropertyValueFactory<TypeEchantillon,Float>("vol_min"));
		unite.setCellValueFactory(new PropertyValueFactory<TypeEchantillon,String>("unite"));
		
		Callback<TableColumn<TypeEchantillon, String>,TableCell<TypeEchantillon, String>> cellFactory=(param)->{
			final TableCell<TypeEchantillon, String> cell=new TableCell<TypeEchantillon, String>(){
				@Override
		        public void updateItem(String item, boolean empty) {
					super.updateItem(item, empty);
					if(empty) { 
						setGraphic(null);setText(null); 
		        	}else { 
		        		final Button detailsButton=new Button("Plus de détails"); 
		    	    	detailsButton.setOnAction(event->{
		    	    		TypeEchantillon p=getTableView().getItems().get(getIndex());
		    			    Alert a=new Alert(Alert.AlertType.INFORMATION);
		    		        a.setContentText(p.getNom()+": "+p.getDescription());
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
	    Echantillons.setVisible(true);
        
        // Wrap the ObservableList in a FilteredList (initially display all data).
        FilteredList<TypeEchantillon> filteredData = new FilteredList<>(dataPat, b -> true);
		
		// 2. Set the filter Predicate whenever the filter changes.
        recherche.textProperty().addListener((observable, oldValue, newValue) -> {
			filteredData.setPredicate(Echantillone -> {
				// If filter text is empty, display all persons.
								
				if (newValue == null || newValue.isEmpty()) { return true; }
				
				// Compare first name and last name of every person with filter text.
				String lowerCaseFilter = newValue.toLowerCase();
				// Filter matches Nom,Prenom, ....
				if (Echantillone.getNom().toLowerCase().indexOf(lowerCaseFilter) != -1 ) { return true; }
				if (Echantillone.getDescription().toLowerCase().indexOf(lowerCaseFilter) != -1 ) { return true; }
				else  return false; // Does not match.
			});
		});
		
		// 3. Wrap the FilteredList in a SortedList. 
		SortedList<TypeEchantillon> sortedData = new SortedList<>(filteredData);
		
		// 4. Bind the SortedList comparator to the TableView comparator.
		// 	  Otherwise, sorting the TableView would have no effect.
		sortedData.comparatorProperty().bind(Echantillons.comparatorProperty());
		
		// 5. Add sorted (and filtered) data to the table.
		Echantillons.setItems(sortedData);
	}
	
	@FXML
    public void Tests(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionTests.fxml"));
		Content.setCenter(p);
    }
	
	@FXML public void Ajouter(final ActionEvent actionEvent) throws IOException {		
		Parent root = FXMLLoader.load(getClass().getResource("/Interfaces/AjouterTypeEchantillon.fxml"));
		Scene scene = new Scene(root,550,320);
		Stage primaryStage=new Stage();
		primaryStage.setScene(scene);
		primaryStage.centerOnScreen();
		primaryStage.resizableProperty().setValue(false);
		primaryStage.setTitle("Ajouter une nouvelle type echantillon");
		primaryStage.show();
	}
	@FXML public void UniteMesure(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionUnitesMesures.fxml"));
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