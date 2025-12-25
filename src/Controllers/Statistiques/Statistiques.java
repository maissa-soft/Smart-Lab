package Controllers.Statistiques;
import java.net.URL;
import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import Models.*;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Side;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Statistiques implements Initializable{

	@FXML private BorderPane stat;
	@FXML private Button statPatients,statMedecins,statEmployes,statProduits,statTests,benefices;
	@FXML private DatePicker dateDebut,dateFin;
	@FXML private Label nbP,nbM,nbE,nbProd,nbT,nbB;
	
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) { 
		LocalDate date=LocalDate.now();
		dateFin.setValue(date);
		date = date.minus(1, ChronoUnit.MONTHS);
		dateDebut.setValue(date);
		nbP.setText(nb(dateDebut.getValue()+"",dateFin.getValue()+""," patient ")+" patients");
		nbM.setText(nb(dateDebut.getValue()+"",dateFin.getValue()+""," medecin ")+" médecins");
		nbE.setText(nb(dateDebut.getValue()+"",dateFin.getValue()+""," employe ")+" employés");
	}
	
	@FXML public void statPatients(ActionEvent e) {
		StyleButton("statPatients");
		CategoryAxis xAxis = new CategoryAxis();  xAxis.setLabel("Date d'abonnement");
	    NumberAxis yAxis = new NumberAxis(); yAxis.setLabel("Nombre des patients");
	    
	    LineChart<String, Number> lineChart = new LineChart(xAxis, yAxis);
	    XYChart.Series dataSeries1 = new XYChart.Series();
	    
	    ResultSet patients=SQLMethods.select("select count(*) as tot,date_abonnement from patient where date_abonnement between '"
				+dateDebut.getValue()+"' and '"+dateFin.getValue()+"' GROUP BY date_abonnement");
	   try {
		   while (patients.next()) { 
			   dataSeries1.getData().add(new XYChart.Data<String, Number>(patients.getString(2),patients.getInt(1)));
		   }
	   } catch (SQLException ex) { ex.printStackTrace();}
	   lineChart.getData().add(dataSeries1);
	   dataSeries1.setName("Statistiques Patients");
	   HBox box=new HBox(lineChart);
	   box.setMaxHeight(300);
	   box.setMaxWidth(600);
	   stat.setCenter(box);
	   nbP.setText(nb(dateDebut.getValue()+"",dateFin.getValue()+""," patient ")+" patients");
		
	}
	@FXML public void statMedecins(ActionEvent e) {
		StyleButton("statMedecins");
		BarChart< Integer, String> barchart;
		
		CategoryAxis xAxis = new CategoryAxis();  xAxis.setLabel("Date d'abonnement");
	    NumberAxis yAxis = new NumberAxis(); yAxis.setLabel("Nombre des médecins");
	    // Create a BarChart
	    BarChart<String, Number> barChart = new BarChart<String, Number>(xAxis, yAxis);
	    // Series 1 
	    XYChart.Series<String, Number> dataSeries1 = new XYChart.Series<String, Number>();
	   
	    ResultSet patients=SQLMethods.select("select count(*) as tot,date_abonnement from medecin where date_abonnement between '"
				+dateDebut.getValue()+"' and '"+dateFin.getValue()+"' GROUP BY date_abonnement");
	    try {
		   while (patients.next()) { 
			   dataSeries1.getData().add(new XYChart.Data<String, Number>(patients.getString(2),patients.getInt(1)));
		   }
	    } catch (SQLException ex) { ex.printStackTrace();}

	    barChart.getData().add(dataSeries1);
	    barChart.setTitle("Statistique d'abonnements des médecins");	      
	    dataSeries1.setName("Statistiques Médecins");
	    HBox box=new HBox(barChart);
		   box.setMaxHeight(300);
		   box.setMaxWidth(600);
	      stat.setCenter(box);

	    nbM.setText(nb(dateDebut.getValue()+"",dateFin.getValue()+""," medecin ")+" médecins");
	}
	@FXML public void statEmployes(ActionEvent e) { 
		StyleButton("statEmployes");
		ResultSet totPatients =SQLMethods.select("select count(*) from employe where type='autre'");
		
		int autres=0;
		try { while (totPatients.next()) { autres=totPatients.getInt(1);} } catch (SQLException ex) { ex.printStackTrace();}
		totPatients =SQLMethods.select("select count(*) from employe where type='admin'");
		
		int admins=0;
		try { while (totPatients.next()) { admins=totPatients.getInt(1);} } catch (SQLException ex) { ex.printStackTrace();}

		 PieChart pieChart = new PieChart();

	        PieChart.Data slice1 = new PieChart.Data("Admins", admins);
	        PieChart.Data slice2 = new PieChart.Data("Autres", autres);

	        pieChart.getData().add(slice1);
	        pieChart.getData().add(slice2);
	       
	        pieChart.setPrefSize(400, 300);

	        /*pieChart.setLegendSide(Side.LEFT);
	        pieChart.setStartAngle(30);
	        final Label caption = new Label("");
	        caption.setTextFill(Color.WHITE);
	        caption.setStyle("-fx-font: 12 arial;");*/

	        final Label caption = new Label("");
	        caption.setTextFill(Color.WHITE);
	        caption.setStyle("-fx-font: 12 arial;");

	        for (final PieChart.Data data : pieChart.getData()) {
	            data.getNode().addEventHandler(MouseEvent.MOUSE_PRESSED, new EventHandler<MouseEvent>() {
	                @Override
	                public void handle(MouseEvent e) {
	                    caption.setTranslateX(e.getSceneX());
	                    caption.setTranslateY(e.getSceneY());

	                    caption.setText(String.valueOf(data.getPieValue()));
	                }
	            });
	        }
	        
	        HBox box=new HBox(pieChart);
	        box.setMaxHeight(300);
		    box.setMaxWidth(600);
		    stat.setCenter(box);
	        
    }
	@FXML public void statProduits(ActionEvent e) { stat.setCenter(new Label("statProduits")); }
	@FXML public void statTests(ActionEvent e) { stat.setCenter(new Label("statTests")); }
	@FXML public void benefices(ActionEvent e) {stat.setCenter(new Label("benefices"));}
	
	private int nb(String debut,String fin,String type) {
		ResultSet totPatients;
		if(type.equals(" employe ")) {
			totPatients=SQLMethods.select("select count(*) as tot from employe");
		}else {
			totPatients=SQLMethods.select("select count(*) as tot from "+type+" where date_abonnement between '"
					+debut+"' and '"+fin+"' order by first_name");
		}
		
		int tot=0;
		try { while (totPatients.next()) { tot=totPatients.getInt(1);} } catch (SQLException ex) { ex.printStackTrace();}
		return tot;	
	}
	
	private void StyleButton(String button) {
		List<Button> l=new ArrayList<Button>();
		l.add(statPatients);l.add(statMedecins);l.add(statEmployes);l.add(statProduits);
		l.add(statTests);l.add(benefices);
		
		for (Button string : l) {
			if(string.getId().equals(button)) { string.setStyle("-fx-background-color: #20a811;");}
			else { 
				string.setStyle("-fx-background-color: #006d7a;");
				string.setStyle("#"+string+":hover{-fx-background-color: #00bed4;}");
			}
		}
	}
}