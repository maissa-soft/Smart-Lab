package Models;

public class DemandeTest{
	private int id,responsable;
	private String Patient,Medecin,priorite,date,status,couleur=null,test,dateEcheance=null;
	public DemandeTest(int id, String Patient,String Medecin,String priorite,String date,String status,String test,int responsable) {
		this.id=id;
		this.Patient=Patient;
		this.Medecin=Medecin;
		this.priorite=priorite;
		this.date=date;
		this.status=status;
		this.test=test;
		this.responsable=responsable;
	}
	public DemandeTest(int id, String Patient,String Med,String priorite,String date,String status,String couleur,String test,int responsable) {
		this.id=id;
		this.Patient=Patient;
		this.priorite=priorite;
		this.date=date;
		if(Med==null) {this.Medecin="Aucun Médecin";}
		else {this.Medecin=Med;}
		this.couleur=couleur;
		this.status=status;
		this.test=test;
		this.responsable=responsable;
	}
	
	public DemandeTest(int id, String Patient,String Med,String date,String status,String dateEcheance,int responsable) {
		this.id=id;
		this.Patient=Patient;
		this.date=date;
		if(Med==null) {this.Medecin="Aucun Médecin";}
		else {this.Medecin=Med;}
		this.status=status;
		this.dateEcheance=dateEcheance;
		this.responsable=responsable;
	}
	public int getResponsable() {return responsable;}
	public void setResponsable(int responsable) {this.responsable = responsable;}
	public String getDateEcheance() {return dateEcheance;}
	public void setDateEcheance(String dateEcheance) {this.dateEcheance = dateEcheance;}
	public String getTest() { return test; }
	public void setTest(String test) { this.test = test;}
	public int getId() {return id;}
	public void setId(int id) {this.id = id;}
	public String getCouleur() {return couleur;}
	public void setCouleur(String couleur) {this.couleur = couleur;}
	public String getPatient() {return Patient;}
	public void setPatient(String patient) {Patient = patient;}
	public String getMedecin() {return Medecin;}
	public void setMedecin(String medecin) {Medecin = medecin;}
	public String getPriorite() {return priorite;}
	public void setPriorite(String priorite) {this.priorite = priorite;}
	public String getDate() {return date;}
	public void setDate(String date) {this.date = date;}
	public String getStatus() {return status;}
	public void setStatus(String status) {this.status = status;}
}