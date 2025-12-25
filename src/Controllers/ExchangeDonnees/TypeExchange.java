package Controllers.ExchangeDonnees;
import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.*;
import Controllers.CreatePdfFiles.CreatePdfFile;
import Controllers.Mails.SendEmail;
import Models.*;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class TypeExchange implements Initializable{
	@FXML private Button annuler,exporter;
	@FXML private CheckBox med,pat;
	
    @Override public void initialize(URL arg0, ResourceBundle arg1){ }
	
	@FXML
    public void annuler(final ActionEvent actionEvent) throws IOException { 
		Stage stage = (Stage) annuler.getScene().getWindow(); stage.close();
    }
	
	@FXML
    public void exporter(final ActionEvent actionEvent) throws IOException { 
		Alert a=new Alert(Alert.AlertType.INFORMATION); 
		String nomMed="",nomPat="",reciverPat="",reciverMed="";
		String transfert_donnees=null;
		ResultSet patient=SQLMethods.select("SELECT file_number,first_name,last_name,email,tel,birthday,insurance_number,responsable "
				+ "from demande_test d,patient p  where d.idPatient=p.id and d.id="+Exchange.idD);
		ResultSet medecin=SQLMethods.select("SELECT first_name,last_name,email from demande_test d,medecin m "
				+ "where d.idMedecin=m.id and d.id="+Exchange.idD);
		DemandeTest d=null;
		ResultSet r=SQLMethods.select("SELECT d.id,pat.first_name,med.first_name,date,status,dateEcheance,transfert_donnees FROM demande_test d,"
				+ "medecin med,patient pat where med.id=d.idMedecin and pat.id=d.idPatient and d.id="+Exchange.idD);
		try {
			while (patient.next()){ nomPat=""+patient.getString(2)+" "+patient.getString(3);reciverPat=patient.getString(4); }
		}catch(Exception e) { e.printStackTrace(); }
		
		try {
			while (medecin.next()){ nomMed=""+medecin.getString(1)+" "+medecin.getString(2);reciverMed=medecin.getString(3); }
		}catch(Exception e) { e.printStackTrace(); }
		
		try {
			while (r.next()) { d=( new DemandeTest(r.getInt(1),r.getString(2),r.getString(3),
					r.getString(4),r.getString(5),r.getString(6),r.getInt(8)));transfert_donnees=r.getString(7);}
			if(d==null) {
				r=SQLMethods.select("SELECT d.id,pat.first_name,date,status,dateEcheance,transfert_donnees,responsable FROM "
						+ "demande_test d,patient pat where idMedecin is null and pat.id=d.idPatient  and d.id="+Exchange.idD);
				while (r.next()) { d=( new DemandeTest(r.getInt(1),r.getString(2),null,
						r.getString(3),r.getString(4),r.getString(5),r.getInt(7)));transfert_donnees=r.getString(6);}
			}
		} catch (SQLException e) { e.printStackTrace();}
		
		new CreatePdfFile(d);
		
		if((pat.isSelected())&&(med.isSelected())) { sendMedAndPat(transfert_donnees,nomMed,nomPat,a,reciverMed,reciverPat); }
		else {
			if(pat.isSelected()){
				sendPat(transfert_donnees,a,nomPat,reciverPat);
				if(med.isSelected()){sendMed(nomMed,a,nomPat,reciverMed);}
			}else {
				if(med.isSelected()){sendMed(nomMed,a,nomPat,reciverMed);}
			}
		}	
		
		Stage stage = (Stage) exporter.getScene().getWindow(); stage.close();
		a.show();
	}
	
	private void sendMedAndPat(String transfert_donnees,String nomMed,String nomPat,Alert a,String reciverMed,String reciverPat) {
		if(pat.isSelected()){
			if(transfert_donnees.equals("oui")) {
				SendEmail.nomfile=("E:demandeAnalyse"+Exchange.idD+".pdf");
				try {
					SendEmail.reciver=reciverPat;
					SendEmail.sendFromGMail("Resultat d'analyses, Laboratoire MeissaLAB",nomPat);
					a.setContentText("Résultat bien transféré.");
					if(nomMed.equals("")) { a.setContentText("Résultat bien transféré au patient "+nomPat+" mais Aucun médecin enregistré pour cette analyse.");}
					else { 
						SendEmail.reciver=reciverMed;
						SendEmail.nomfile=("E:demandeAnalyse"+Exchange.idD+".pdf");
					    try {
					    	SendEmail.sendFromGMail("Resultat d'analyses, Laboratoire MeissaLAB",nomPat);
						    a.setContentText("Résultat bien transféré au médecin "+nomMed+" at aussi au patient "+nomPat);
					    }catch(Exception ex) {a.setContentText("Résultat n'est pas transféré, réessayer plus tard"); }
					}
					
				}catch(Exception ex) {a.setContentText("Résultat n'est pas transféré, réessayer plus tard"); }
				
			}else { 				
				if(nomMed.equals("")) { a.setContentText("Le patient "+nomPat+" doit payé un montant, et Aucun médecin enregistré pour cette analyse.");}
				else { 
					SendEmail.reciver=reciverMed;
					SendEmail.nomfile=("E:demandeAnalyse"+Exchange.idD+".pdf");
				    try {
				    	SendEmail.sendFromGMail("Resultat d'analyses, Laboratoire MeissaLAB",nomPat);
					    a.setContentText("Résultat bien transféré au médecin "+nomMed);
				    }catch(Exception ex) {a.setContentText("Résultat n'est pas transféré, réessayer plus tard"); }
				}
			}
		}
	}
	
	private void sendMed(String nomMed,Alert a,String nomPat,String reciverMed) {
		if(nomMed.equals("")) { a.setContentText("Aucun médecin enregistré pour cette analyse.");}
		else { 
			SendEmail.reciver=reciverMed;
			SendEmail.nomfile=("E:demandeAnalyse"+Exchange.idD+".pdf");
		    try {
		    	SendEmail.sendFromGMail("Resultat d'analyses, Laboratoire MeissaLAB",nomPat);
			    a.setContentText("Résultat bien transféré.");
		    }catch(Exception ex) {a.setContentText("Résultat n'est pas transféré, réessayer plus tard"); }
		}
	}
	
	private void sendPat(String transfert_donnees,Alert a,String nomPat,String reciverPat) {
		if(transfert_donnees.equals("oui")) {
			SendEmail.nomfile=("E:demandeAnalyse"+Exchange.idD+".pdf");
			try {
				SendEmail.reciver=reciverPat;
				SendEmail.sendFromGMail("Resultat d'analyses, Laboratoire MeissaLAB",nomPat);
				a.setContentText("Résultat bien transféré.");
			}catch(Exception ex) {a.setContentText("Résultat n'est pas transféré, réessayer plus tard"); }
			
		}else { a.setContentText("Le patient doit payé un montant.");}
	}
}