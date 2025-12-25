package Controllers.Medecins;

import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import Models.Medecin;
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

public class GestionMedecins implements Initializable{
	
	@FXML private BorderPane Content,BorderContentDemandeTest;
	@FXML private ComboBox<String> listMeds;
	@FXML private TableView<Medecin> tableMeds;
	@FXML private TableColumn<Medecin, String> id,nom,prenom,spesiality,tel,email,adresse ;
    @FXML private TableColumn details ;
    
    @FXML private TextField ChercherParTel;
	
    private ObservableList<String> data=FXCollections.observableArrayList();
    
    @FXML private RadioButton AncienMed;
    @FXML private RadioButton NouveauMed;
    @FXML private RadioButton ListeMeds;
    
    @FXML private Label result;
    
    @FXML private GridPane chercherMedecin;
    
    @FXML private Button nouveauMed,ancientMed;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		if(listMeds!=null) {
			ResultSet res=SQLMethods.select("SELECT m.code, first_name,last_name,address,tel,email,libelle as speciality from medecin m,specialtie  y where m.speciality=y.id ORDER BY first_name");
			try {
				//id,nom,prenom,adresse,tel,email,speciality,code
				while (res.next()) { data.add( new String(res.getString(1)+": "+res.getString(2)+" "+res.getString(3))); }
				listMeds.setItems(data);
			} catch (SQLException e) { e.printStackTrace(); }
		}
	}
	
	@FXML
    public void Action(final ActionEvent actionEvent) throws IOException { 
		ObservableList<Medecin> dataPat=FXCollections.observableArrayList();
		
		//System.out.println(listMeds.getValue());
		final String SEPARATEUR = ":";
        String conte =listMeds.getValue();
        String mots[] = conte.split(SEPARATEUR);
        String code_pat_selec=(mots[0]);
        
		ResultSet res=SQLMethods.select("SELECT m.id, first_name,last_name,address,tel,email,libelle as speciality,m.code "
				+ "from medecin m,specialtie y where m.speciality=y.id  and m.code='"+code_pat_selec+"'");
		try {
			//id,nom,prenom,adresse,tel,email,speciality,code
			while (res.next()) {
				dataPat.add( new Medecin(res.getInt(1),res.getString(2),res.getString(3),res.getString(4),res.getString(5),
								res.getString(6),res.getString(7),res.getString(8)));
			}
		} catch (SQLException e) { e.printStackTrace();}
		//id,nom,prenom,adresse,tel,email,speciality,code
		id.setCellValueFactory(new PropertyValueFactory<Medecin,String>("code"));
		nom.setCellValueFactory(new PropertyValueFactory<Medecin,String>("nom"));
		prenom.setCellValueFactory(new PropertyValueFactory<Medecin,String>("prenom"));
		spesiality.setCellValueFactory(new PropertyValueFactory<Medecin,String>("speciality"));
		email.setCellValueFactory(new PropertyValueFactory<Medecin,String>("email"));
		tel.setCellValueFactory(new PropertyValueFactory<Medecin,String>("tel"));
		adresse.setCellValueFactory(new PropertyValueFactory<Medecin,String>("adresse"));
		
		Callback<TableColumn<Medecin, String>,TableCell<Medecin, String>> cellFactory=(param)->{
			final TableCell<Medecin, String> cell=new TableCell<Medecin, String>(){
				@Override
		        public void updateItem(String item, boolean empty) {
					super.updateItem(item, empty);
					if(empty) {  setGraphic(null);setText(null); }
					else { 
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
	    details.setCellFactory(cellFactory);
		tableMeds.setItems(dataPat);
		tableMeds.setVisible(true);
    }	
	
	@FXML public void ChercherMed(final ActionEvent actionEvent) throws IOException { 
		if(ChercherParTel.getText()!="") {
			ObservableList<Medecin> dataPat=FXCollections.observableArrayList();       
			ResultSet res=SQLMethods.select("SELECT m.id, first_name,last_name,address,tel,email,libelle as speciality,m.code "
					+ "from medecin m,specialtie y where m.speciality=y.id and tel='"+ChercherParTel.getText()+"'");
			try {
				while (res.next()) {
					dataPat.add( new Medecin(res.getInt(1),res.getString(2),res.getString(3),res.getString(4),res.getString(5),
							res.getString(6),res.getString(7),res.getString(8)));
				}
			} catch (SQLException e) { e.printStackTrace();}
			
			if(dataPat.size()==0) { result.setText("Aucun médecin avec cet numéro."); }
			else {
				tableMeds.getProperties().put("tableRefreshKey", Boolean.TRUE);
		    	tableMeds.setVisible(true);
		    	//suivantMed.setVisible(true);
		    	id.setCellValueFactory(new PropertyValueFactory<Medecin,String>("code"));
				nom.setCellValueFactory(new PropertyValueFactory<Medecin,String>("nom"));
				prenom.setCellValueFactory(new PropertyValueFactory<Medecin,String>("prenom"));
				spesiality.setCellValueFactory(new PropertyValueFactory<Medecin,String>("speciality"));
				email.setCellValueFactory(new PropertyValueFactory<Medecin,String>("email"));
				tel.setCellValueFactory(new PropertyValueFactory<Medecin,String>("tel"));
				adresse.setCellValueFactory(new PropertyValueFactory<Medecin,String>("adresse"));
				tableMeds.setItems(dataPat);
				tableMeds.setItems(dataPat);
			}
		}else {result.setText("Entrer le numéro de télephone SVP."); }
	}
	
	@FXML public void SelectionnerMed(final ActionEvent actionEvent) throws IOException { 
    	tableMeds.refresh();
    	tableMeds.setVisible(true);
    	final String SEPARATEUR=":";String conte=listMeds.getValue();
    	String codeMed="";
    	if(conte!=null) { String mots[]=conte.split(SEPARATEUR);codeMed=(mots[0]); }
		ResultSet res=SQLMethods.select("SELECT m.id, first_name,last_name,address,tel,email,libelle as speciality,m.code "
				+ "from medecin m,specialtie y where m.speciality=y.id and m.code='"+codeMed+"'");
		ObservableList<Medecin> dataPat=FXCollections.observableArrayList();    
		try {
			while (res.next()) {
				dataPat.add(new Medecin(res.getInt(1),res.getString(2),res.getString(3),res.getString(4),res.getString(5),
						res.getString(6),res.getString(7),res.getString(8)));
			}
		} catch (SQLException e) { e.printStackTrace();}
		
		id.setCellValueFactory(new PropertyValueFactory<Medecin,String>("code"));
		nom.setCellValueFactory(new PropertyValueFactory<Medecin,String>("nom"));
		prenom.setCellValueFactory(new PropertyValueFactory<Medecin,String>("prenom"));
		spesiality.setCellValueFactory(new PropertyValueFactory<Medecin,String>("speciality"));
		email.setCellValueFactory(new PropertyValueFactory<Medecin,String>("email"));
		tel.setCellValueFactory(new PropertyValueFactory<Medecin,String>("tel"));
		adresse.setCellValueFactory(new PropertyValueFactory<Medecin,String>("adresse"));
		tableMeds.setItems(dataPat);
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