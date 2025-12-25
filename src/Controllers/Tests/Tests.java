package Controllers.Tests;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.*;
import Models.Test;
import Models.SQLMethods;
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
//programmateur Sekhri Roumeissa ^-^ tel: 0657693945
public class Tests implements Initializable{
	@FXML private BorderPane Content;
	
	@FXML private Button UniteMesure,Categories,TypeRecipients,TypeEchantillions,Ajouter,Tests;
	
	@FXML private TextField recherche;
	
	@FXML private TableView<Test> tests;
	@FXML private TableColumn<Test, String> test,alias,categorie,categorie_mere,valeurs_ref,unite_mesure,type_recipient ;
    @FXML private TableColumn<Test, Float> prix;
    @FXML private TableColumn action ;
    

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) { 
		ObservableList<Test> dataPat=FXCollections.observableArrayList();       
		ResultSet res=SQLMethods.select("select * from loinctablecore");
		try {
			while (res.next()) { 
				if((res.getString(12)!=null)) {
					dataPat.add(new Test(0,res.getString(3),res.getString(12),res.getString(9),res.getString(11),
							res.getString(5),res.getString(6),res.getString(7),0,res.getString(13)));
				}else {
					dataPat.add(new Test(0,res.getString(3),"",res.getString(9),res.getString(11),
							res.getString(5),res.getString(6),res.getString(7),0,res.getString(13)));
				}
			}
		} catch (SQLException e) { e.printStackTrace();}
		
		test.setCellValueFactory(new PropertyValueFactory<Test,String>("test"));
		alias.setCellValueFactory(new PropertyValueFactory<Test,String>("alias"));
		categorie.setCellValueFactory(new PropertyValueFactory<Test,String>("catégorie"));
		categorie_mere.setCellValueFactory(new PropertyValueFactory<Test,String>("sous_catégorie"));
		prix.setCellValueFactory(new PropertyValueFactory<Test,Float>("prix"));
		valeurs_ref.setCellValueFactory(new PropertyValueFactory<Test,String>("valeur_references"));
		unite_mesure.setCellValueFactory(new PropertyValueFactory<Test,String>("unite"));
		type_recipient.setCellValueFactory(new PropertyValueFactory<Test,String>("type_recipient"));
		
		Callback<TableColumn<Test, String>,TableCell<Test, String>> cellFactory=(param)->{
			final TableCell<Test, String> cell=new TableCell<Test, String>(){
				@Override
		        public void updateItem(String item, boolean empty) {
					super.updateItem(item, empty);
					if(empty) { 
						setGraphic(null);setText(null); 
		        	}else { 
		        		final Button modifier=new Button("Paramètre test"); 
		        		modifier.setOnAction(event->{
		    		    	Test p=getTableView().getItems().get(getIndex());
		    			    Alert a=new Alert(Alert.AlertType.INFORMATION);
		    		        a.setContentText("Modifier,Supprimer ou désactiver le test "+p.getTest()+":"+p.getAlias()+" de la catégorie "+p.getCatégorie());
		    		        a.show();
		    	    	});
		        		
		    		    setGraphic(modifier);
		    		    setText(null);
		            }
		        }
	         };
	         return cell;
		};
	    action.setCellFactory(cellFactory);
	    tests.setVisible(true);
        
        // Wrap the ObservableList in a FilteredList (initially display all data).
        FilteredList<Test> filteredData = new FilteredList<>(dataPat, b -> true);
		
		// 2. Set the filter Predicate whenever the filter changes.
        recherche.textProperty().addListener((observable, oldValue, newValue) -> {
			filteredData.setPredicate(Teste -> {
				// If filter text is empty, display all persons.
								
				if (newValue == null || newValue.isEmpty()) { return true; }
				
				// Compare first name and last name of every person with filter text.
				String lowerCaseFilter = newValue.toLowerCase();
				// Filter matches Nom,Prenom, ....
				if (Teste.getTest().toLowerCase().indexOf(lowerCaseFilter) != -1 ) { return true; }
				else if (Teste.getAlias().toLowerCase().indexOf(lowerCaseFilter) != -1) { return true; }
				else if(Teste.getCatégorie().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
				else if((Teste.getSous_catégorie()+"").toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
				else if(Teste.getUnite().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
				else if(Teste.getValeur_references().toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
				else if(Teste.getType_recipient().toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
				else if((Teste.getPrix()+"").toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
				else  return false; // Does not match.
				
			});
		});
		
		// 3. Wrap the FilteredList in a SortedList. 
		SortedList<Test> sortedData = new SortedList<>(filteredData);
		// 4. Bind the SortedList comparator to the TableView comparator.
		// 	  Otherwise, sorting the TableView would have no effect.
		sortedData.comparatorProperty().bind(tests.comparatorProperty());
		// 5. Add sorted (and filtered) data to the table.
		tests.setItems(sortedData);
	}
	
	@FXML public void Ajouter(final ActionEvent actionEvent) throws IOException { 
		Parent root = FXMLLoader.load(getClass().getResource("/Interfaces/AjouterTest.fxml"));
		Scene scene = new Scene(root,600,580);
		Stage primaryStage=new Stage();
		primaryStage.setScene(scene);
		primaryStage.centerOnScreen();
		primaryStage.resizableProperty().setValue(false);
		primaryStage.setTitle("Ajouter un nouveau Test");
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
	@FXML public void UniteMesure(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionUnitesMesures.fxml"));
		Content.setCenter(p);
	}
	@FXML public void Tests(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionTests.fxml"));
		Content.setCenter(p);
	}
}