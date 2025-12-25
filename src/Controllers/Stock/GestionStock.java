package Controllers.Stock;

import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

import Models.Produit;
import Models.SQLMethods;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class GestionStock implements Initializable{
	
	@FXML private BorderPane Content,BorderContentDemandeTest;
	@FXML private Button ParcAuto;
	@FXML MenuButton produitsEtConsomables;
	@FXML private TextField recherche,quantity,code;
	@FXML private Label type;
    

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) { 
		MenuItem prodChimique=new MenuItem("Produits Chimiques"),prodInformatique=new MenuItem("Produits Informatiques"),
				prodAutre=new MenuItem("Autre Produits");
		produitsEtConsomables.getItems().add(prodChimique);
		produitsEtConsomables.getItems().add(prodInformatique);
		produitsEtConsomables.getItems().add(prodAutre);
		type.setText("Produits Chimiques");
		
		BorderPane Stock;
		try {
			Stock = FXMLLoader.load(getClass().getResource("/Interfaces/GestionStockChimique.fxml"));
			BorderContentDemandeTest.setCenter(Stock);
		} catch (IOException e) { e.printStackTrace(); }
		cliqueInfo(prodInformatique);
		cliqueChimique(prodChimique);
		cliqueAutre(prodAutre);
	}
	
	private void cliqueChimique(MenuItem prodChimique) {
		prodChimique.setOnAction(event->{
			type.setText("Produits Chimiques");
			BorderPane StockInfo;
			try {
				StockInfo = FXMLLoader.load(getClass().getResource("/Interfaces/GestionStockChimique.fxml"));
				BorderContentDemandeTest.setCenter(StockInfo);
			} catch (IOException e) { e.printStackTrace(); }
			}
		);
	}
	private void cliqueInfo(MenuItem prodInformatique) {
		prodInformatique.setOnAction(event->{
			type.setText("Produits Informatiques");
			BorderPane StockInfo;
			try {
				StockInfo = FXMLLoader.load(getClass().getResource("/Interfaces/GestionStockInfo.fxml"));
				BorderContentDemandeTest.setCenter(StockInfo);
			} catch (IOException e) { e.printStackTrace(); }
			}
		);
	}
	private void cliqueAutre(MenuItem prodAutre) {
		prodAutre.setOnAction(event->{
			type.setText("Autre Produits");
			BorderPane StockInfo;
			try {
				StockInfo = FXMLLoader.load(getClass().getResource("/Interfaces/GestionStockAutre.fxml"));
				BorderContentDemandeTest.setCenter(StockInfo);
			} catch (IOException e) { e.printStackTrace(); }
			}
		);
	}
    @FXML public void produitsEtConsomables(final ActionEvent actionEvent) throws IOException { }
    @FXML public void ParcAuto(final ActionEvent actionEvent) throws IOException { }
    @FXML public void Consommer(final ActionEvent actionEvent) throws IOException {
    	Produit Prod=null;
    	ResultSet res=SQLMethods.select("SELECT * from produit where id="+code.getText());
		try {
			while (res.next()) { Prod=(new Produit(res.getInt(1),res.getString(2),res.getString(3),res.getString(4),
							res.getInt(5),res.getInt(6),res.getInt(7)));}
		} catch (SQLException e) { e.printStackTrace();}
		if(Prod==null) {
			Alert a=new Alert(Alert.AlertType.INFORMATION);
	        a.setContentText("Aucun produit avec ce code");
	        a.show();
		}else {
			Alert a=new Alert(Alert.AlertType.CONFIRMATION);
			//vérifier le stock
	        a.setContentText(quantity.getText()+" de "+Prod.getNom()+" de type "+Prod.getType()+" va etre consommé.");
	        
	        Optional<ButtonType> result = a.showAndWait();
	    	if(!result.isPresent() || result.get() != ButtonType.OK) {
	    		System.out.println("Produit n'est pas diminué");
	    	} else {
	    		System.out.println("Produit diminué");
	    		code.setText("");quantity.setText("");
	    	}
		}
    }
}