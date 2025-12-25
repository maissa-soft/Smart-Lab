package Controllers.Stock;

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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.stage.*;
import javafx.util.Callback;

public class GestionStockInfo implements Initializable{
    
	@FXML private BorderPane Content;
	@FXML private TableView<Produit> produitsInfo;
	@FXML private TableColumn<Produit, String> produit,type,codeBarre;
    @FXML private TableColumn<Produit, Float> prix;
    @FXML private TableColumn<Produit, Integer> quantStock,quantMin ;
    @FXML private TableColumn action ;
    @FXML private TextField recherche;
    public static int idProduit;
    
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) { 
		ObservableList<Produit> dataProd=FXCollections.observableArrayList();       
		ResultSet res=SQLMethods.select("SELECT * from produit where category like 'Informatique' order by nom");
		try {
			while (res.next()) { 
				dataProd.add(new Produit(res.getInt(1),res.getString(2),res.getString(3),res.getString(4),
							res.getInt(5),res.getInt(6),res.getInt(7)));
			}
		} catch (SQLException e) { e.printStackTrace();}
		
		produit.setCellValueFactory(new PropertyValueFactory<Produit,String>("nom"));
		type.setCellValueFactory(new PropertyValueFactory<Produit,String>("type"));
		quantStock.setCellValueFactory(new PropertyValueFactory<Produit,Integer>("quantStock"));
		prix.setCellValueFactory(new PropertyValueFactory<Produit,Float>("prix"));
		quantMin.setCellValueFactory(new PropertyValueFactory<Produit,Integer>("quantMin"));
		codeBarre.setCellValueFactory(new PropertyValueFactory<Produit,String>(null));
		
		Callback<TableColumn<Produit, String>,TableCell<Produit, String>> cellFactory=(param)->{
			final TableCell<Produit, String> cell=new TableCell<Produit, String>(){
				@Override
		        public void updateItem(String item, boolean empty) {
					super.updateItem(item, empty);
					if(empty) { 
						setGraphic(null);setText(null); 
		        	}else { 
		        		final Button modifier=new Button("Consulter détails"); 
		        		modifier.setOnAction(event->{
		        			Produit p=getTableView().getItems().get(getIndex());
		        			idProduit=p.getId();
		    		        try {
		    		        	BorderPane pane = FXMLLoader.load(getClass().getResource("/Interfaces/GestionStockInfoProduit.fxml"));
			    				ObservableList<Node> childrens = Content.getChildren();
			    				Content.getChildren().removeAll(childrens);
			    				Content.setCenter(pane);
		    		        }catch(Exception e) { e.printStackTrace(); }
		    	    	});
		    		    setGraphic(modifier);
		    		    setText(null);
		            }
		        }
	         };
	         return cell;
		};
	    action.setCellFactory(cellFactory);       
	    // Wrap the ObservableList in a FilteredList (initially display all data).
        FilteredList<Produit> filteredData = new FilteredList<>(dataProd, b -> true);
		
		// 2. Set the filter Predicate whenever the filter changes.
        recherche.textProperty().addListener((observable, oldValue, newValue) -> {
			filteredData.setPredicate(Prod -> {
				// If filter text is empty, display all persons.
								
				if (newValue == null || newValue.isEmpty()) { return true; }
				
				// Compare first name and last name of every person with filter text.
				String lowerCaseFilter = newValue.toLowerCase();
				// Filter matches Nom,Prenom, ....
				if (Prod.getNom().toLowerCase().indexOf(lowerCaseFilter) != -1 ) { return true; }
				else if (Prod.getType().toLowerCase().indexOf(lowerCaseFilter) != -1) { return true; }
				else if(Prod.getCategory().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
				else if(Prod.getPrix()+"".toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
				else if(Prod.getQuantMin()+"".toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
				else if(Prod.getQuantStock()+"".toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
				else  return false; // Does not match.				
			});
		});
		
		// 3. Wrap the FilteredList in a SortedList. 
		SortedList<Produit> sortedData = new SortedList<>(filteredData);
		
		// 4. Bind the SortedList comparator to the TableView comparator.
		// 	  Otherwise, sorting the TableView would have no effect.
		sortedData.comparatorProperty().bind(produitsInfo.comparatorProperty());
		
		// 5. Add sorted (and filtered) data to the table.
		produitsInfo.setItems(sortedData);
	}

	@FXML public void gestionEquipements(final ActionEvent actionEvent) throws IOException { 	}
    @FXML public void produitsEtConsomables(final ActionEvent actionEvent) throws IOException { }
    @FXML public void ParcAuto(final ActionEvent actionEvent) throws IOException { }
    @FXML public void Ajouter(final ActionEvent actionEvent) throws IOException { 
    	Parent root = FXMLLoader.load(getClass().getResource("/Interfaces/AjouterProduitInfo.fxml"));
		Scene scene = new Scene(root,600,400);
		Stage primaryStage=new Stage();
		primaryStage.setScene(scene);
		primaryStage.centerOnScreen();
		primaryStage.resizableProperty().setValue(false);
		primaryStage.setTitle("Ajouter un nouveau produit informatique");
		primaryStage.show();
    }
}