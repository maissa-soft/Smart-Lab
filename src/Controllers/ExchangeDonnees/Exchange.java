package Controllers.ExchangeDonnees;
import java.net.URL;

import java.sql.*;
import java.util.*;
import Controllers.CreatePdfFiles.*;
import Models.*;
import javafx.collections.*;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Callback;

public class Exchange implements Initializable{
	@FXML private BorderPane Content;
    
    @FXML private TableView<DemandeTest> Exchange;
    @FXML private TableColumn<DemandeTest, String> patient,medecin,demande,responsable,dateCreation,dateEcheance;
    @FXML private TableColumn impression,action;
    
    protected static int idD;
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) { 
		if(Exchange!=null) { 
			ObservableList<DemandeTest> dataD=FXCollections.observableArrayList();  
			ResultSet res=SQLMethods.select("SELECT d.id,pat.first_name,med.first_name,date,status,dateEcheance,responsable "
					+ "FROM demande_test d,medecin med,patient pat where med.id=d.idMedecin and pat.id=d.idPatient and "
					+ "status='valide'");
			try {
				while (res.next()) { dataD.add( new DemandeTest(res.getInt(1),res.getString(2),res.getString(3),
						res.getString(4),res.getString(5),res.getString(6),res.getInt(7))); }
				res=SQLMethods.select("SELECT d.id,pat.first_name,date,status,dateEcheance FROM demande_test d,patient pat where "
						+ "idMedecin is null and pat.id=d.idPatient and STATUS='valide'");
				while (res.next()) { dataD.add( new DemandeTest(res.getInt(1),res.getString(2),null,
						res.getString(3),res.getString(4),res.getString(5),res.getInt(6))); }
			} catch (SQLException e) { e.printStackTrace();}
			    
			patient.setCellValueFactory(new PropertyValueFactory<DemandeTest,String>("Patient"));
			medecin.setCellValueFactory(new PropertyValueFactory<DemandeTest,String>("Medecin"));
			demande.setCellValueFactory(new PropertyValueFactory<DemandeTest,String>("id"));
			responsable.setCellValueFactory(new PropertyValueFactory<DemandeTest,String>("responsable"));
			dateCreation.setCellValueFactory(new PropertyValueFactory<DemandeTest,String>("date"));
			dateEcheance.setCellValueFactory(new PropertyValueFactory<DemandeTest,String>("date"));
			Callback<TableColumn<DemandeTest, String>,TableCell<DemandeTest, String>> cellFactory=(param)->{
				final TableCell<DemandeTest, String> cell=new TableCell<DemandeTest, String>(){
					@Override
			        public void updateItem(String item, boolean empty) {
						super.updateItem(item, empty);
						if(empty) { setGraphic(null);setText(null); }
						else { 
			        		final Button detailsButton=new Button("Exporter"); 
			        		setGraphic(detailsButton);  setText(null);
			    		    detailsButton.setOnAction(event->{
			    		    	DemandeTest d=getTableView().getItems().get(getIndex());
			    		    	idD=d.getId();
			    		    	try {
			    		    		Parent root = FXMLLoader.load(getClass().getResource("/Interfaces/Exportation.fxml"));
			    		    		Scene scene = new Scene(root,300,200);
			    	    			//scene.setFill(Color.TRANSPARENT);
			    	    			Stage primaryStage=new Stage();
			    	    			primaryStage.setScene(scene);
			    	    			//primaryStage.initStyle(StageStyle.TRANSPARENT);
			    	    			primaryStage.centerOnScreen();
			    	    			primaryStage.setTitle("Exportation de résultats");
			    	    			primaryStage.resizableProperty().setValue(false);
			    	    			primaryStage.show();
			    	        	}catch(Exception ex) {}
			    	    	}); 
			            }
			        }
		         };
		         return cell;
			};	
			action.setCellFactory(cellFactory);
			
			cellFactory=(param)->{
				final TableCell<DemandeTest, String> cell=new TableCell<DemandeTest, String>(){
					@Override
			        public void updateItem(String item, boolean empty) {
						super.updateItem(item, empty);
						if(empty) { setGraphic(null);setText(null); }
						else { 
			        		final Button detailsButton=new Button("Imprimer"); 
			        		setGraphic(detailsButton); setText(null);
			    		    detailsButton.setOnAction(event->{
			    		    	DemandeTest d=getTableView().getItems().get(getIndex());
			    		    	new CreatePdfFile(d); 
			    	    	});
			            }
			        }
		         };
		         return cell;
			};	
			impression.setCellFactory(cellFactory);
			Exchange.setItems(dataD);
		}
	}
}