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

public class GestionProduit implements Initializable{
    
	@FXML private Label nom,origine,prix,quantStock,quantMin ;
	@FXML private TableView<ProduitEntre> produitsEntre;
	@FXML private TableColumn<ProduitEntre, String> dateEntre,dateExp;
    @FXML private TableColumn<ProduitEntre, Integer> id,quantEntre;
    
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) { 
		
		int idP=0;
		if(GestionStockInfo.idProduit!=0) idP=GestionStockInfo.idProduit;
		else if(GestionStockChimique.idProduit!=0) idP=GestionStockChimique.idProduit;
		else idP=GestionStockAutre.idProduit;
			
		Produit Prod=null;    
		ResultSet res=SQLMethods.select("SELECT * from produit where id="+idP);
		ResultSet res1=SQLMethods.select("SELECT * FROM produitentre where id_produit="+idP);
		try {
			while (res.next()) { Prod=(new Produit(res.getInt(1),res.getString(2),res.getString(3),res.getString(4),
							res.getInt(5),res.getInt(6),res.getInt(7)));}
		} catch (SQLException e) { e.printStackTrace();}
		
		nom.setText(Prod.getNom());
		origine.setText(Prod.getType());
		prix.setText(Prod.getPrix()+"");
		quantStock.setText(Prod.getQuantStock()+"");
		quantMin.setText(Prod.getQuantMin()+"");		
		
		ObservableList<ProduitEntre> dataProd=FXCollections.observableArrayList();       
		try {
			while (res1.next()) {dataProd.add(new ProduitEntre(res1.getInt(1),res1.getString(3),
					res1.getInt(2),res1.getInt(4),res1.getString(5))); }
		} catch (SQLException e) { e.printStackTrace();}
		dateEntre.setCellValueFactory(new PropertyValueFactory<ProduitEntre,String>("dateEntre"));
		dateExp.setCellValueFactory(new PropertyValueFactory<ProduitEntre,String>("dateExp"));
		quantEntre.setCellValueFactory(new PropertyValueFactory<ProduitEntre,Integer>("quantity"));
		id.setCellValueFactory(new PropertyValueFactory<ProduitEntre,Integer>("id"));
		produitsEntre.setItems(dataProd);
		
		GestionStockChimique.idProduit=0;
		GestionStockInfo.idProduit=0;
	}
	
	@FXML public void gestionEquipements(final ActionEvent actionEvent) throws IOException {}
    @FXML public void produitsEtConsomables(final ActionEvent actionEvent) throws IOException { }
    @FXML public void ParcAuto(final ActionEvent actionEvent) throws IOException { }
    @FXML public void Augmenter(final ActionEvent event) throws IOException{ }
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