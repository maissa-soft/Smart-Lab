package Models;

public class Medecin {
	private int id;
	private String nom,prenom,adresse,tel,email,speciality,code;
	
	public Medecin(int id, String nom, String prenom, String adresse, String tel, String email, String speciality,String code) {
		super();
		this.id = id;
		this.nom = nom;
		this.prenom = prenom;
		this.adresse = adresse;
		this.tel = tel;
		this.email = email;
		this.speciality = speciality;
		this.code=code;
	}
	
	public int getId() { return id; }
	public void setId(int id) { this.id = id; }
	public String getNom() { return nom;	}
	public void setNom(String nom) {	this.nom = nom;}
	public String getCode() { return code;	}
	public void setCode(String code) {	this.code = code;}
	public String getPrenom() { return prenom; }
	public void setPrenom(String prenom) { this.prenom = prenom; }
	public String getAdresse() { return adresse; }
	public void setAdresse(String adresse) { this.adresse = adresse; }
	public String getTel() { return tel; }
	public void setTel(String tel) { this.tel = tel; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public String getSpeciality() { return speciality; }
	public void setSpeciality(String speciality) { this.speciality = speciality; }	
}