package Controllers.Patients;
import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;
import com.barcodelib.barcode.Linear;
import Models.*;
import javafx.collections.*;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AjouterPatient implements Initializable{
	@FXML private BorderPane Content;
	@FXML private Button Ajouter;
	
	//Info Patient
	@FXML private TextField nom,prenom,email,tel,assurance;
	@FXML private DatePicker Date_Nais;
	@FXML private RadioButton Gender_mas,Gender_fem,promo_non,promo_oui;
	@FXML private TextArea adresse;
	@FXML private ComboBox<String> type_promotion,TypeAssurance,wilaya;
	
	//Info Médecin
    @FXML private TextField nom_medecin,prenom_medecin,email_medecin,tel_medecin;
	@FXML private ComboBox<String> spesiality_med;
	@FXML private TextArea adresse_medecin;
	
	@FXML private Label result;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		TypeAssurance.getItems().addAll("CASNOS","CNAS","Autre");
		TypeAssurance.setOnAction(actionEvent->{ assurance.setVisible(true);});
		
        ObservableList<String> data=FXCollections.observableArrayList();
		ResultSet res=SQLMethods.select("select * from specialtie order by libelle");
		try {
			while (res.next()) { data.add(res.getString(2)); }
		} catch (SQLException e) { e.printStackTrace();}
		spesiality_med.setItems(data);
		setWilayas();
	}
	
	@FXML
    public void promotion(final ActionEvent actionEvent) throws IOException { 
		if(promo_oui.isSelected()) {
			ObservableList<String> list=FXCollections.observableArrayList();
			list.addAll("Gift","Réduction 40%","Age 10%");
			type_promotion.setItems(list);
			type_promotion.setVisible(true);
		}
		if(promo_non.isSelected()) { type_promotion.setVisible(false); }
    }
	
	@FXML
    public void SocialSecurity(final ActionEvent actionEvent) throws IOException {  assurance.setVisible(true); }
	
	@FXML
    public void AjouterPatient(final ActionEvent actionEvent) throws IOException { 
		result.setText("");
		String genre; LocalDate s=Date_Nais.getValue();
		int id_spec=0;String code_mal=null,code_med=null;String code_spec=null;
		ResultSet spec=SQLMethods.select("select * from specialtie where libelle ='"+spesiality_med.getValue()+"'");
		
		try { while (spec.next()) { id_spec=spec.getInt(1);code_spec=spec.getString(3);} } 
		catch (SQLException e) { e.printStackTrace(); }
		if(Gender_mas.isSelected()) {genre="Masculin";}else {genre="Femenin";}
		//Ajouter patient
		if((nom.getText()!="")&&(prenom.getText()!="")&&(Date_Nais.getValue()!=null)
				&&(email.getText()!="")&&(adresse.getText()!="")&&(tel.getText()!="")
				&&(assurance.getText()!=null)&&(wilaya.getValue()!="Sélectionner la wilaya")) {
			if(tel.getText().length()==10) { 
				AjouterPatient(code_mal,s,genre);
				//ajouter médecin
				if((nom_medecin.getText()!="")&&(prenom_medecin.getText()!="")&&(email_medecin.getText()!="")
						&&(adresse_medecin.getText()!="")&&(tel_medecin.getText()!="")) { AjouterMedecin(code_med,code_spec,id_spec);	}
				else { result.setText(result.getText()+" Médecin n'est pas ajouté, remplir les champs obligatoires");}
			}
			else { result.setText(result.getText()+", Numéro de Tel doit contenir 10 chiffre");}		
		}else {result.setText("Remplir les champs obligatoires"); }
    }
	
	@FXML 
    public void ancientPat(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionPatientsChercher.fxml"));
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
    }
	
	@FXML
    public void nouveauPat(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionPatientsAjouter.fxml"));
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
    }
	
	@FXML
    public void listePat(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionPatientsListe.fxml"));
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
    }
	
	private void AjouterPatient(String code_mal,LocalDate s,String genre) {
		int c=createRandomNumber();		
		String code="";
		if(c<10) {code=("00000"+c);} else if(c<100) {code=("0000"+c);} else if(c<1000){code=("000"+c);}
		else if(c<10000){code=("00"+c);} else if(c<100000){code=("0"+c);} else{code=(""+c);}
		
		code_mal=(nom.getText()).substring(0,1)+""+(prenom.getText()).substring(0,1)+""+(tel.getText()).substring(8,10)
				+""+(s.toString()).substring(2,4);
		LocalDate date=LocalDate.now();
		boolean res_insertion=false;
		
		if(promo_oui.isSelected()) {
			res_insertion=SQLMethods.RunSqlCom("INSERT INTO patient(file_number,first_name,last_name,email,tel,birthday,"
				+ "gender,address,insurance_number,code,date_abonnement,promotion,type_promotion,type_assurance,wilaya) "
				+ "VALUES ('"+code_mal+"','"+nom.getText()+"','"+prenom.getText()+"','"+email.getText()+"','"+tel.getText()
				+"','"+Date_Nais.getValue()+"','"+genre+"','"+adresse.getText()+"','"+assurance.getText()+"','"+code
				+ "','"+date+"','oui','"+type_promotion.getValue()+"','"+TypeAssurance.getValue()+"',"+WilayaId()+")");
		}else {
			if((TypeAssurance.getValue()=="")||(assurance.getText()=="")) {
				res_insertion=SQLMethods.RunSqlCom("INSERT INTO patient(file_number,first_name,last_name,email,tel,birthday,"
					+ "gender,address,code,date_abonnement,wilaya) VALUES ('"+code_mal+"','"
					+ nom.getText()+"','"+prenom.getText()+"','"+email.getText()+"','"+tel.getText()+"','"
					+ Date_Nais.getValue()+"','"+genre+"','"+adresse.getText()+"','"+code+"','"
					+ date+"',"+WilayaId()+")"); 
			}else {
				res_insertion=SQLMethods.RunSqlCom("INSERT INTO patient(file_number,first_name,last_name,email,tel,birthday,"
					+ "gender,address,insurance_number,code,date_abonnement,type_assurance,wilaya) VALUES ('"+code_mal+"','"
					+ nom.getText()+"','"+prenom.getText()+"','"+email.getText()+"','"+tel.getText()+"','"
					+ Date_Nais.getValue()+"','"+genre+"','"+adresse.getText()+"','"+assurance.getText()+"','"+code+"','"
					+ date+"','"+TypeAssurance.getValue()+"',"+WilayaId()+")"); 	
			}	
		}
		
		if(res_insertion) {
			result.setText(result.getText()+" Patient bien ajouté.");
			
			ResultSet patient=SQLMethods.select("select * from patient where code="+code);
			try {
				while (patient.next()) { 
					try { createBarcode(patient.getInt(1)); } 
					catch (Exception e) { e.printStackTrace(); }
				}
			} catch (SQLException e) { e.printStackTrace();}
		}else { result.setText(result.getText()+" Patient n'est pas ajouté, Vérifier les informations entrées.");}
	}
	
	private void AjouterMedecin(String code_med,String code_spec,int id_spec) {
		code_med=(nom_medecin.getText()).substring(0,1)+""+(prenom_medecin.getText()).substring(0,1)+"/"+code_spec;
		SQLMethods.RunSqlCom("INSERT INTO medecin(first_name,last_name,speciality,code,address)"+ "VALUES ('"+nom_medecin.getText()+
				             "','"+prenom_medecin.getText()+"',"+id_spec+",'"+code_med+"','"+adresse_medecin.getText()+"')");
		result.setText(result.getText()+", Médecin bien ajouté.");
	}

	private int createRandomNumber() {
		Random random = new Random();  int c=0;
		do {
			try {
				c=0+random.nextInt(999999-100000);
				ResultSet codeRandomPat=SQLMethods.select("select * from patient where code="+c);
				if(codeRandomPat.absolute (1)) { c=0; }
			}catch(Exception e) {e.printStackTrace();}
		}while(c==0);
		return c;
	}
	
	private void createBarcode(int id) throws Exception{
		ResultSet patient=SQLMethods.select("select * from patient where id="+id);
		String code_mal="",nom="",prenom="";
		try {
			while (patient.next()) { 
				code_mal=code_mal+patient.getInt(16)+""+(patient.getString(7)).substring(2,4)+""+(patient.getString(7)).substring(5,7)
						+""+(patient.getString(7)).substring(8,10);//+""+patient.getInt(17);
				nom=patient.getString(3);prenom=patient.getString(4);
			}
		} catch (SQLException e) { e.printStackTrace();}
		SQLMethods.RunSqlCom("UPDATE patient SET barcode='"+nom+"-"+prenom+"-"+code_mal+".png' WHERE id="+id);
		//Creation barcode
		Linear barcode = new Linear();
		barcode.setType(Linear.CODE128B);
		barcode.setUOM(Linear.UOM_PIXEL);
		barcode.setY(35); barcode.setX(0);
		barcode.setData(code_mal);
		barcode.setBarcodeWidth(168);
		barcode.setBarcodeHeight(58);
		barcode.renderBarcode("F:\\barcode\\patients\\"+nom+"-"+prenom+"-"+code_mal+".png");
	}
	
	public String WilayaId() {
		final String SEPARATEUR = ":"; String conte =wilaya.getValue();
        String mots[] = conte.split(SEPARATEUR); 
        String WilayaId=(mots[0]);
		return WilayaId;
	}
	
	private void setWilayas() {
		ObservableList<String> listWilayas=FXCollections.observableArrayList();
		listWilayas.add("1: Adrar");listWilayas.add("2: Chlef");listWilayas.add("3: Laghouat");listWilayas.add("4: Oum El Bouaghi");
		listWilayas.add("5: Batna");listWilayas.add("6: Bejaia");listWilayas.add("7: Biskra");listWilayas.add("8: Bechar");listWilayas.add("9: Blida");
		listWilayas.add("10: Bouira");listWilayas.add("11: Tamanrasset");listWilayas.add("12: Tebessa");listWilayas.add("13: Tlemcen");listWilayas.add("14: Tiaret");
		listWilayas.add("15: Tizi Ouzou");listWilayas.add("16: Alger");listWilayas.add("17: Djelfa");listWilayas.add("18: Jijel");
		listWilayas.add("19: Setif");listWilayas.add("20: Saida");listWilayas.add("21: Skikda");listWilayas.add("22: Sidi Bel Abbes");
		listWilayas.add("23: Annaba");listWilayas.add("24: Guelma");listWilayas.add("25: Constantine");listWilayas.add("26: Médéa");listWilayas.add("27: Mostaganem");
		listWilayas.add("28: M\'Sila");listWilayas.add("29: Mascara");listWilayas.add("30: Ouargla");listWilayas.add("31: Oran");listWilayas.add("32: El Bayadh");
		listWilayas.add("33: Illizi");listWilayas.add("34: Bordj Bou Arreridj");listWilayas.add("35: Boumerdes");listWilayas.add("36: El Tarf");listWilayas.add("37: Tindouf");
		listWilayas.add("38: Tissemsilt");listWilayas.add("39: El Oued");listWilayas.add("40: Khenchela");listWilayas.add("41: Souk Ahras");listWilayas.add("42: Tipaza");
		listWilayas.add("43: Mila");listWilayas.add("44: Aïn Defla");listWilayas.add("45: Naâma");listWilayas.add("46: Aïn Témouchent");listWilayas.add("47: Ghardaïa");
		listWilayas.add("48: Relizane");listWilayas.add("49: Timimoun");listWilayas.add("50: Bordj Badji Mokhtar");listWilayas.add("51: Ouled Djellal");
		listWilayas.add("52: Béni Abbès");listWilayas.add("53: In Salah");listWilayas.add("54: In Guezzam");listWilayas.add("55: Touggourt");
		listWilayas.add("56: Djanet");listWilayas.add("57: El M\'Ghair");listWilayas.add("58: El Meniaa");
		wilaya.setItems(listWilayas);
	}
}