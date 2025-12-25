package Models;

public class Resultat {
	private String patient,medecin,test,unite,couleur,date,valeur_references,valide;
	private int idResult;
	private float resultats;
	
	public Resultat(int idResult,String patient,String medecin,String test,String unite,float resultats,
			String date,String couleur,String valeur_references,String valide) {
		this.idResult=idResult;
		this.patient=patient;
		this.medecin=medecin;
		this.test=test;
		this.unite=unite;
		this.resultats=resultats;
		this.date=date;
		this.valide=valide;
		this.couleur=couleur;
		this.valeur_references=valeur_references;
	}
	
	public Resultat(Resultat r) {
		this.idResult=r.getIdResult();
		this.patient=r.getPatient();
		this.medecin=r.getMedecin();
		this.test=r.getTest();
		this.unite=r.getUnite();
		this.resultats=r.getResultats();
		this.date=r.getDate();
		this.valide=r.getValide();
		this.couleur=r.getCouleur();
		this.valeur_references=r.getValeur_references();
	}
	public String getValide() {return valide;}
	public void setValide(String valide) {this.valide = valide;}
	public String getDate() {return date;}
	public String getValeur_references() {return valeur_references;}
	public void setValeur_references(String valeur_references) {this.valeur_references = valeur_references;}
	public void setDate(String date) {this.date = date;}
	public String getPatient() {return patient;}
	public void setPatient(String patient) {this.patient = patient;}
	public String getMedecin() {return medecin;}
	public void setMedecin(String medecin) {this.medecin = medecin;}
	public String getTest() {return test;}
	public void setTest(String test) {this.test = test;}
	public String getUnite() {return unite;}
	public void setUnite(String unite) {this.unite = unite;}
	public float getResultats() {return resultats;}
	public void setResultats(float resultats) {this.resultats = resultats;}
	public String getCouleur() {return couleur;}
	public void setCouleur(String couleur) {this.couleur = couleur;}
	public int getIdResult() {return idResult;	}
	public void setIdResult(int idResult) {this.idResult = idResult;}
}