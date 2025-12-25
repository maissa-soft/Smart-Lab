package Controllers.Employees;

import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

import Models.Employe;
import Models.Patient;
import Models.SQLMethods;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import javafx.util.Callback;

public class ListeEmployes implements Initializable{
	
	@FXML private BorderPane Content;
	
	@FXML private TableView<Employe> tableEmp;
	@FXML private TableColumn<Employe, String> id,nom,prenom,type,tel,email,adresse ;
    @FXML private TableColumn details ;

    @FXML private TextField recherche;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		ObservableList<Employe> dataPat=FXCollections.observableArrayList();       
		ResultSet res=SQLMethods.select("SELECT * from employe ORDER BY first_name");
		try {while (res.next()) { dataPat.add(new Employe(res.getInt(1),res.getString(2),res.getString(3),res.getString(4),
				res.getString(5),res.getString(6),res.getString(7),res.getString(8),res.getString(9),res.getString(10)));}}
		catch (SQLException e) { e.printStackTrace();}
		id.setCellValueFactory(new PropertyValueFactory<Employe,String>("code"));
		nom.setCellValueFactory(new PropertyValueFactory<Employe,String>("nom"));
		prenom.setCellValueFactory(new PropertyValueFactory<Employe,String>("prenom"));
		type.setCellValueFactory(new PropertyValueFactory<Employe,String>("type"));
		email.setCellValueFactory(new PropertyValueFactory<Employe,String>("email"));
		tel.setCellValueFactory(new PropertyValueFactory<Employe,String>("tel"));
		adresse.setCellValueFactory(new PropertyValueFactory<Employe,String>("address"));
		
		Callback<TableColumn<Employe, String>,TableCell<Employe, String>> cellFactory=(param)->{
			final TableCell<Employe, String> cell=new TableCell<Employe, String>(){
				@Override
		        public void updateItem(String item, boolean empty) {
					super.updateItem(item, empty);
					if(empty) { 
						setGraphic(null);setText(null); 
		        	}else { 
		        		final Button detailsButton=new Button("Plus de détails"); 
		    	    	detailsButton.setOnAction(event->{
		    		    	Employe p=getTableView().getItems().get(getIndex());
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
	    details.setCellFactory(cellFactory);
	    tableEmp.setVisible(true);
        FilteredList<Employe> filteredData = new FilteredList<>(dataPat, b -> true);
        recherche.textProperty().addListener((observable, oldValue, newValue) -> {
			filteredData.setPredicate(employee -> {
				if (newValue == null || newValue.isEmpty()) { return true; }
				String lowerCaseFilter = newValue.toLowerCase();
				if(employee.getEmail()==null) {
					if (employee.getNom().toLowerCase().indexOf(lowerCaseFilter) != -1 ) { return true; }
					else if (employee.getPrenom().toLowerCase().indexOf(lowerCaseFilter) != -1) { return true; }
					else if(employee.getTel().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
					else if(employee.getCode().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
					else if(employee.getAddress().toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
					else  return false; // Does not match.
				}else {
					if (employee.getNom().toLowerCase().indexOf(lowerCaseFilter) != -1 ) { return true; }
					else if (employee.getPrenom().toLowerCase().indexOf(lowerCaseFilter) != -1) { return true; }
					else if(employee.getEmail().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
					else if(employee.getTel().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
					else if(employee.getCode().toLowerCase().indexOf(lowerCaseFilter) != -1 ){ return true; }
					else if(employee.getAddress().toLowerCase().indexOf(lowerCaseFilter) != -1 ){return true; }
					else  return false; // Does not match.
				}
			});
		});
		SortedList<Employe> sortedData = new SortedList<>(filteredData);
		sortedData.comparatorProperty().bind(tableEmp.comparatorProperty());
		tableEmp.setItems(sortedData);
	}
	
	@FXML public void nouveauEmp(final ActionEvent actionEvent) throws IOException {
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionEmployesAjouter.fxml"));
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
	}

	@FXML public void ancientEmp(final ActionEvent actionEvent) throws IOException {
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionEmployesChercher.fxml"));
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
	}

	@FXML public void listeEmp(final ActionEvent actionEvent) throws IOException {
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionEmployesListeEmployes.fxml"));
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
	}
}