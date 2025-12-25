package Controllers.Employees;

import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import Models.Employe;
import Models.SQLMethods;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import javafx.util.Callback;

public class GestionEmployes implements Initializable{
	
	@FXML private BorderPane Content;
	@FXML private ComboBox<String> listEmps;
	@FXML private TableView<Employe> tableEmps;
	@FXML private TableColumn<Employe, String> id,nom,prenom,type,tel,email,adresse ;
    @FXML private TableColumn details ;
    @FXML private TextField ChercherParTel;
    @FXML private Label result;
    private ObservableList<String> data=FXCollections.observableArrayList();

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		if(listEmps!=null) {
			ResultSet res=SQLMethods.select("SELECT * from employe ORDER BY first_name");
			try {
				//id,nom,prenom,adresse,tel,email,speciality,code
				while (res.next()) { data.add( new String(res.getString(9)+": "+res.getString(2)+" "+res.getString(3)));}
				listEmps.setItems(data);
			} catch (SQLException e) { e.printStackTrace(); }
		}
	}
	
	@FXML
    public void SelectionnerEmp(final ActionEvent actionEvent) throws IOException { 
		ObservableList<Employe> dataPat=FXCollections.observableArrayList();
		final String SEPARATEUR = ":"; String conte =listEmps.getValue(); String mots[] = conte.split(SEPARATEUR); String code_pat_selec=(mots[0]);
		ResultSet res=SQLMethods.select("SELECT * from Employe where code='"+code_pat_selec+"'");
		try {while (res.next()) { dataPat.add(new Employe(res.getInt(1),res.getString(2),res.getString(3),res.getString(4)
				,res.getString(5),res.getString(6),res.getString(7),res.getString(8),res.getString(9),res.getString(10)));}} 
		catch (SQLException e) { e.printStackTrace();}
		//id,nom,prenom,adresse,tel,email,speciality,code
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
					if(empty) {  setGraphic(null);setText(null); }
					else { 
		        		final Button detailsButton=new Button("Plus de détails"); 
		    	    	detailsButton.setOnAction(event->{
		    		    	Employe p=getTableView().getItems().get(getIndex());
		    			    Alert a=new Alert(Alert.AlertType.INFORMATION);a.setContentText(p.getCode()+":"+p.getNom()+" "+p.getPrenom());a.show();
		    	    	});
		    		    setGraphic(detailsButton);setText(null);
		            }
		        }
	         };
	         return cell;
		};
	    details.setCellFactory(cellFactory);
		tableEmps.setItems(dataPat);
		tableEmps.setVisible(true);
    }
	
	@FXML
    public void ChercherEmp(final ActionEvent actionEvent) throws IOException { 
		ObservableList<Employe> dataPat=FXCollections.observableArrayList();
		ResultSet res=SQLMethods.select("SELECT * from Employe where tel='"+ChercherParTel.getText()+"'");
		try {while (res.next()) { dataPat.add(new Employe(res.getInt(1),res.getString(2),res.getString(3),res.getString(4)
				,res.getString(5),res.getString(6),res.getString(7),res.getString(8),res.getString(9),res.getString(10)));}} 
		catch (SQLException e) { e.printStackTrace();}
		if(dataPat.size()==0) { result.setText("Aucun employé avec cet numéro."); }
		//id,nom,prenom,adresse,tel,email,speciality,code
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
					if(empty) {  setGraphic(null);setText(null); }
					else { 
		        		final Button detailsButton=new Button("Plus de détails"); 
		    	    	detailsButton.setOnAction(event->{
		    		    	Employe p=getTableView().getItems().get(getIndex());
		    			    Alert a=new Alert(Alert.AlertType.INFORMATION);a.setContentText(p.getCode()+":"+p.getNom()+" "+p.getPrenom());a.show();
		    	    	});
		    		    setGraphic(detailsButton);setText(null);
		            }
		        }
	         };
	         return cell;
		};
	    details.setCellFactory(cellFactory);
		tableEmps.setItems(dataPat);
		tableEmps.setVisible(true);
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