package Controllers;
import java.io.IOException;
import java.net.URL;
import java.util.*;

import Controllers.Connexion.Connexion;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

//programmateur Sekhri Roumeissa ^-^ tel: 0657693945
public class Accueil implements Initializable{
	@FXML private BorderPane BorderContent;
	@FXML public Button Deconnexion,GestionPatients,Accueil,GestionMedecins,GestionTestsEtEchantillons,GestionDemandesTest,GestionResultats,
	GestionEquipements,GestionEmployes,GestionStock,TableauDeBord,EchangeDeDonnées;
	@FXML private Menu Bienvenue;
	@FXML private MenuItem DeconnexionMenu;
	@FXML private MenuBar Menu;
	
	@FXML private Button AnalysesPageAcceuil,GestionPatientsPageAcceuil,DemandesTestsPageAcceuil,GestionResultsPageAcceuil,
	GestionEmployesPageAcceuil,StatistiquePageAcceuil;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		if(BorderContent!=null) {
			try {
				BorderPane Pane= FXMLLoader.load(getClass().getResource("/Interfaces/PageAccueil.fxml"));
				BorderContent.setCenter(Pane);
			} catch (IOException e) { e.printStackTrace();}
		}
		if(Bienvenue!=null) {
			Bienvenue.setText("Bienvenue "+Connexion.userAuth.getNom()+" "+Connexion.userAuth.getPrenom());
		}
	}
	
	@FXML
    public void GestionPatients(final ActionEvent actionEvent) throws IOException {  
		StyleButton("GestionPatients");
		BorderPane GestionPatientsChercherPane = FXMLLoader.load(getClass().getResource("/Interfaces/GestionPatientsChercher.fxml"));
		BorderContent.setCenter(GestionPatientsChercherPane);
    }
	
	@FXML public void Accueil(final ActionEvent actionEvent) throws IOException { 
		StyleButton("Accueil");
		BorderPane Pane = FXMLLoader.load(getClass().getResource("/Interfaces/PageAccueil.fxml"));
		BorderContent.setCenter(Pane);
	}
	
	@FXML public void DeconnexionMenu(final ActionEvent actionEvent) throws IOException { 
	    Stage primaryStage=new Stage();
		Stage stage = (Stage) Menu.getScene().getWindow();
		Connexion.userAuth=null;
	    stage.close();
	    
	    Parent root = FXMLLoader.load(getClass().getResource("/Interfaces/Connexion.fxml"));
		Scene scene = new Scene(root,600,280);
		primaryStage.setScene(scene);
		primaryStage.centerOnScreen();
		primaryStage.resizableProperty().setValue(false);
		primaryStage.setTitle("Connexion à Smart-Lab");
		primaryStage.show();
	}
	
	@FXML public void Deconnexion(final ActionEvent actionEvent) throws IOException { 
	    Stage primaryStage=new Stage();
		Stage stage = (Stage) Deconnexion.getScene().getWindow();
		Connexion.userAuth=null;
	    stage.close();
	    
	    Parent root = FXMLLoader.load(getClass().getResource("/Interfaces/Connexion.fxml"));
		Scene scene = new Scene(root,600,280);
		primaryStage.setScene(scene);
		primaryStage.centerOnScreen();
		primaryStage.resizableProperty().setValue(false);
		primaryStage.setTitle("Connexion à Smart-Lab");
		primaryStage.show();
	}
	@FXML public void GestionMedecins(final ActionEvent actionEvent) throws IOException {	
		StyleButton("GestionMedecins");
		BorderPane GestionPatientsChercherPane = FXMLLoader.load(getClass().getResource("/Interfaces/GestionMedecinsChercher.fxml"));
		BorderContent.setCenter(GestionPatientsChercherPane);
	}
	@FXML public void GestionTestsEtEchantillons(final ActionEvent actionEvent) throws IOException {
		StyleButton("GestionTestsEtEchantillons");
		BorderPane Pane = FXMLLoader.load(getClass().getResource("/Interfaces/GestionTests.fxml"));
	    BorderContent.setCenter(Pane);
	}
	@FXML public void GestionDemandesTest(final ActionEvent actionEvent) throws IOException {
		StyleButton("GestionDemandesTest");
		BorderPane Pane = FXMLLoader.load(getClass().getResource("/Interfaces/DemandeTestPatient.fxml"));
		BorderContent.setCenter(Pane);
	}
	@FXML public void GestionEquipements(final ActionEvent actionEvent) throws IOException {
		StyleButton("GestionEquipements");
		BorderPane Pane = FXMLLoader.load(getClass().getResource("/Interfaces/GestionEquipmentsAjouter.fxml"));
	    BorderContent.setCenter(Pane);
	}
	@FXML public void GestionEmployes(final ActionEvent actionEvent) throws IOException { 
		StyleButton("GestionEmployes");
		BorderPane Pane = FXMLLoader.load(getClass().getResource("/Interfaces/GestionEmployesChercher.fxml"));
	    BorderContent.setCenter(Pane);
	}
	@FXML public void GestionStock(final ActionEvent actionEvent) throws IOException { 
		StyleButton("GestionStock");
		BorderPane Pane = FXMLLoader.load(getClass().getResource("/Interfaces/GestionStock.fxml"));
	    BorderContent.setCenter(Pane);
	}
	@FXML public void TableauDeBord(final ActionEvent actionEvent) throws IOException { 
		StyleButton("TableauDeBord");
		BorderPane Pane = FXMLLoader.load(getClass().getResource("/Interfaces/Statistiques.fxml"));
	    BorderContent.setCenter(Pane);
	}
	@FXML public void EchangeDeDonnées(final ActionEvent actionEvent) throws IOException {
		StyleButton("EchangeDeDonnées");
		BorderPane Pane = FXMLLoader.load(getClass().getResource("/Interfaces/ExhangeDeDonnees.fxml"));
	    BorderContent.setCenter(Pane);
	}
	@FXML public void GestionResultats(final ActionEvent actionEvent) throws IOException { 
		StyleButton("GestionResultats");
		BorderPane Pane = FXMLLoader.load(getClass().getResource("/Interfaces/GestionResultats.fxml"));
	    BorderContent.setCenter(Pane);
	}
	
	public void StyleButton(String button) {
		List<Button> l=new ArrayList<Button>();
		l.add(GestionPatients);l.add(Accueil);l.add(GestionMedecins);l.add(GestionTestsEtEchantillons);
		l.add(GestionDemandesTest);l.add(GestionResultats);l.add(GestionEquipements);l.add(GestionEmployes);
		l.add(GestionStock);l.add(TableauDeBord);l.add(EchangeDeDonnées);
		
		for (Button string : l) {
			if(string.getId().equals(button)) { string.setStyle("-fx-background-color: #20a811;");}
			else { 
				string.setStyle("-fx-background-color: #006d7a;");
				string.setStyle("#"+string+":hover{-fx-background-color: #00bed4;}");
			}
		}
	}
}