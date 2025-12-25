package Controllers.Equipements;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.*;

import Models.SQLMethods;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.*;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class AjouterEquipement implements Initializable{

	@FXML private BorderPane Content;
	@FXML private Button Ajouter,ficheTechnique;
		
	//Info Employe
    @FXML private TextField nom,modele,num_serie,fabricant;
	@FXML private ComboBox<String> type;
	@FXML private TextArea description;
	@FXML private DatePicker dateAchat,dateArret;
	
	@FXML private Label result,labelArret;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
        ObservableList<String> data=FXCollections.observableArrayList();
		data.add("oui");data.add("non");
		type.setItems(data);
		dateArret.setVisible(false);
		labelArret.setVisible(false);
	}
	
	@FXML
    public void Ajouter(final ActionEvent actionEvent) throws IOException { 
		result.setText("");
		if((nom.getText()!="")&&(modele.getText()!="")&&(!dateAchat.getValue().equals(""))
				&&(description.getText()!="")&&(num_serie.getText()!="")&&(fabricant.getText()!="")) {
			//code=(nom.getText()).substring(0,1)+""+num_serie.getText()+""+(modele.getText()).substring(0,1);
			
			boolean res=SQLMethods.RunSqlCom("INSERT INTO equipement(nom,modele,num_serie,description,active,dateAchat,fabricant)"
					+ "VALUES ('"+nom .getText()+"','"+modele .getText()+"','"+num_serie.getText()+"','"
					+description.getText()+"','"+type.getValue()+"','"+dateAchat .getValue()+"','"+fabricant.getText()+"')");
			if(res) {result.setText("Equipement bien ajouté.");}
			else { result.setText("Equipement n'est pas ajouté.");}
		}else {result.setText("Vous deviez remplir les champs obligatoire");}
    }
	
	@FXML public void nouveauEmp(final ActionEvent actionEvent) throws IOException {}
	
	@FXML public void ancientEmp(final ActionEvent actionEvent) throws IOException {}
	
	@FXML public void Type(final ActionEvent actionEvent) throws IOException {
		if(type.getValue().equals("non")){dateArret.setVisible(true); labelArret.setVisible(true);}
		else {dateArret.setVisible(false); labelArret.setVisible(false);}
	}

	@FXML public void listeEmp(final ActionEvent actionEvent) throws IOException {
	    BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionEquipmentsListe.fxml"));
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
	}
	
	@FXML public void AjouterFiche(final ActionEvent actionEvent) throws IOException{
		Stage stage=new Stage();
		stage.setTitle("File Chooser Sample");
		 
        final FileChooser fileChooser = new FileChooser();
		ficheTechnique.setOnAction(
	            (EventHandler<ActionEvent>) new EventHandler<ActionEvent>() {
	                @Override
	                public void handle(final ActionEvent e) {
	                    configureFileChooser(fileChooser);
	                    File file = fileChooser.showOpenDialog(stage);
	                    if (file != null) { ficheTechnique.setText(file.getName());/*openFile(file);*/ }
	                }
	            });
	}
	 private static void configureFileChooser(final FileChooser fileChooser){                           
	        fileChooser.setTitle("View Pictures");
	        fileChooser.setInitialDirectory(   new File(System.getProperty("user.home")));
	 }

	private void openFile(File file) {
		 Desktop desktop = Desktop.getDesktop();
		 try { desktop.open(file);} 
		 catch (IOException ex) {ex.printStackTrace();  }
     }
}