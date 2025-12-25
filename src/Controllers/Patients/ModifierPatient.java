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
import javafx.scene.text.Text;

public class ModifierPatient implements Initializable{
	@FXML private BorderPane Content;
	@FXML private Button ButtonModifier;
	
	@FXML private TextField nom,prenom,email,tel,assurance;
	@FXML private Text ancienNom,ancienPrenom,ancienEmail,ancienTel,ancienAssurance,
	                   ancienDateNais,ancienAdresse,ancienWilaya,ancienPromotion;
	@FXML private DatePicker Date_Nais;
	@FXML private RadioButton promo_non,promo_oui;
	@FXML private TextArea adresse;
	@FXML private ComboBox<String> type_promotion,TypeAssurance,wilaya;

	@FXML private Label modifier;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		TypeAssurance.getItems().addAll("CASNOS","CNAS","Autre");
		TypeAssurance.setOnAction(actionEvent->{ assurance.setVisible(true);});
		setWilayas();
		ancienNom.setText(ListePatients.patientAModifier.getNom());	
		ancienPrenom.setText(ListePatients.patientAModifier.getPrenom());	
		ancienEmail.setText(ListePatients.patientAModifier.getEmail());	
		ancienTel.setText(ListePatients.patientAModifier.getTel());	
		if(ListePatients.patientAModifier.getAssurance()!=null){ancienAssurance.setText(ListePatients.patientAModifier.getAssurance());}
		else{ancienAssurance.setText("Type d'assurance");}
		
		ancienAdresse.setText(ListePatients.patientAModifier.getAdresse());	
		ancienPromotion.setText("Promotion");	
		ancienDateNais.setText(ListePatients.patientAModifier.getDate_nais());	
		ancienWilaya.setText(ListePatients.patientAModifier.getWilaya());
		
		ButtonModifier.setText("Modifier "+ListePatients.patientAModifier.getPrenom());
		modifier.setText("Modifier Patient: "+ListePatients.patientAModifier.getNom()+" "+ListePatients.patientAModifier.getPrenom());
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
	
	@FXML public void SocialSecurity(final ActionEvent actionEvent) throws IOException {  assurance.setVisible(true); }
	
	@FXML
    public void ModifierPatient(final ActionEvent actionEvent) throws IOException { 
		modifier.setText("");
		LocalDate s=Date_Nais.getValue();
		String code_mal=null,nomS,prenomS,dateNaisS,emailS,telS,adresseS,assuranceS="",wilayaS="";
		boolean change=false,res_insertion;
		
		if(nom.getText()!=""){nomS=nom.getText();change=true;}else{nomS=ListePatients.patientAModifier.getNom();}
		if(prenom.getText()!=""){prenomS=prenom.getText();change=true;}else{prenomS=ListePatients.patientAModifier.getPrenom();}
		if(Date_Nais.getValue()!=null){ dateNaisS=Date_Nais.getValue()+"";change=true;}else{dateNaisS=ListePatients.patientAModifier.getDate_nais();}
		if(email.getText()!=""){emailS=email.getText();}else{emailS=ListePatients.patientAModifier.getEmail(); }
		if(tel.getText()!=""){telS=tel.getText();change=true;}else{telS=ListePatients.patientAModifier.getTel();}
		if(adresse.getText()!=""){adresseS=adresse.getText();}else{adresseS=ListePatients.patientAModifier.getAdresse();}
		if(assurance.getText()==""){assuranceS=ListePatients.patientAModifier.getAssurance();}else{assuranceS=assurance.getText();}
	
		if(wilaya.getValue()==null){wilayaS=WilayaIdFromName(ListePatients.patientAModifier.getWilaya()); }
		else{wilayaS=WilayaId(wilaya.getValue());change=true;}

		if(telS.length()==10) { 
			if((assuranceS.length()==12)||(assuranceS.length()==0)) {
				if(change) {
					code_mal=nomS.substring(0,1)+""+prenomS.substring(0,1)+""+telS.substring(8,10)+""+dateNaisS.substring(2,4);
					if(promo_oui.isSelected()) {
						if(assuranceS.length()==0) {
							res_insertion=SQLMethods.RunSqlCom("UPDATE patient SET first_name='"+nomS+"',last_name='"+prenomS+"',"
									+"email='"+emailS+"',tel='"+telS+"',birthday='"+dateNaisS+"',address='"+adresseS+"',"
									+"insurance_number=null,code='"+code_mal+"',promotion='oui',type_promotion='"
									+type_promotion.getValue()+"',type_assurance='"+TypeAssurance.getValue()+"',wilaya='"
									+wilayaS+"' WHERE id="+ListePatients.patientAModifier.getId());
						}else {
							if(assuranceS.equals(ListePatients.patientAModifier.getAssurance())) {
								res_insertion=SQLMethods.RunSqlCom("UPDATE patient SET first_name='"+nomS+"',last_name='"+prenomS+"',"
										+"email='"+emailS+"',tel='"+telS+"',birthday='"+dateNaisS+"',address='"+adresseS+"',code='"
										+code_mal+"',promotion='oui',type_promotion='"+type_promotion.getValue()+"',wilaya='"+wilayaS
										+"' WHERE id="+ListePatients.patientAModifier.getId());
							}else {
								res_insertion=SQLMethods.RunSqlCom("UPDATE patient SET first_name='"+nomS+"',last_name='"+prenomS+"',"
										+"email='"+emailS+"',tel='"+telS+"',birthday='"+dateNaisS+"',address='"+adresseS+"',"+"insurance_number='"
										+assuranceS+"',code='"+code_mal+"',promotion='oui',type_promotion='"+type_promotion.getValue()+"',type_assurance='"
										+TypeAssurance.getValue()+"',wilaya='"+wilayaS+"' WHERE id="
										+ListePatients.patientAModifier.getId());
							}
							
						}
					}else {
						if(assuranceS.length()==0) {
							res_insertion=SQLMethods.RunSqlCom("UPDATE patient SET first_name='"+nomS+"',last_name='"+prenomS+"',"
									+"email='"+emailS+"',tel='"+telS+"',birthday='"+dateNaisS+"',address='"+adresseS+"',"
									+"insurance_number=null,code='"+code_mal+"',promotion='non',type_promotion=null,type_assurance=null,"
									+"wilaya='"+wilayaS+"' WHERE id="+ListePatients.patientAModifier.getId());
						}else {
							if(assuranceS.equals(ListePatients.patientAModifier.getAssurance())) {
								res_insertion=SQLMethods.RunSqlCom("UPDATE patient SET first_name='"+nomS+"',last_name='"+prenomS+"',"
										+"email='"+emailS+"',tel='"+telS+"',birthday='"+dateNaisS+"',address='"+adresseS+"',code='"
										+code_mal+"',promotion='non',type_promotion=null,wilaya='"+wilayaS+"' WHERE id="
										+ListePatients.patientAModifier.getId());
							}else {
								res_insertion=SQLMethods.RunSqlCom("UPDATE patient SET first_name='"+nomS+"',last_name='"+prenomS+"',"
										+"email='"+emailS+"',tel='"+telS+"',birthday='"+dateNaisS+"',address='"+adresseS+"',"+"insurance_number='"
										+assuranceS+"',code='"+code_mal+"',promotion='non',type_promotion=null,type_assurance='"
										+TypeAssurance.getValue()+"',wilaya='"+wilayaS+"' WHERE id="
										+ListePatients.patientAModifier.getId());
							}
						}
					}
					try { createBarcode(ListePatients.patientAModifier.getId()); } 
					catch (Exception e) { e.printStackTrace(); }
				}else {
					if(promo_oui.isSelected()) {
						res_insertion=SQLMethods.RunSqlCom("UPDATE patient SET email='"+emailS+"',address='"+adresseS+"',"
							    +"insurance_number='"+assuranceS+"',promotion='oui',type_promotion='"+type_promotion.getValue()
							    +"',type_assurance='"+TypeAssurance.getValue()+"' WHERE id="
								+ListePatients.patientAModifier.getId());
					}else {
						res_insertion=SQLMethods.RunSqlCom("UPDATE patient SET email='"+emailS+"',address='"+adresseS+"',"
							    +"insurance_number='"+assuranceS+"',promotion='non',type_promotion=null,type_assurance='"
								+TypeAssurance.getValue()+"' WHERE id="
								+ListePatients.patientAModifier.getId());
					}
				}
				if(res_insertion)modifier.setText("Patien bien modifié");else modifier.setText("Patien n'est pas modifié");
			}else {modifier.setText(modifier.getText()+", Numéro d'assurance doit contenir 12 chiffre");}
		}else { modifier.setText(modifier.getText()+", Numéro de Tel doit contenir 10 chiffre"); }	
    }
	
	@FXML public void ancientPat(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionPatientsChercher.fxml"));
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
    }
	
	@FXML public void nouveauPat(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionPatientsAjouter.fxml"));
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
    }
	
	@FXML public void listePat(final ActionEvent actionEvent) throws IOException { 
		BorderPane p = FXMLLoader.load(getClass().getResource("/Interfaces/GestionPatientsListe.fxml"));
		ObservableList<Node> childrens = Content.getChildren();
		Content.getChildren().removeAll(childrens);
		Content.setCenter(p);
    }
	
	private void createBarcode(int id) throws Exception{
		ResultSet patient=SQLMethods.select("select * from patient where id="+id);
		String code_mal="",nom="",prenom="";
		try {
			while (patient.next()) { 
				code_mal=code_mal+patient.getInt(16)+""+(patient.getString(7)).substring(2,4)+""+(patient.getString(7)).substring(5,7)
						+""+(patient.getString(7)).substring(8,10);//+""+patient.getString(17);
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
	
	public String WilayaId(String wilaya) {
		final String SEPARATEUR = ":"; String conte =wilaya;
        String mots[] = conte.split(SEPARATEUR); 
        String WilayaId=(mots[0]);
		return WilayaId;
	}
	public String WilayaIdFromName(String wilaya) {
		ResultSet res=SQLMethods.select("SELECT * FROM wilayas WHERE name='"+wilaya+"'");
		try {
			while (res.next()) {
				return res.getInt(1)+"";
			}
		} catch (SQLException e) { e.printStackTrace();}
		 return null;
	}
}