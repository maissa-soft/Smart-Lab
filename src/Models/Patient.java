package Models;

public class Patient {
	private String nom,prenom,date_nais,adresse,tel,email,genre,num_file,date_abonnement,assurance,wilaya;
	private int id;
	
	public Patient(int id,String nom,String prenom,String date_nais,String adresse,String tel,String email,
			       String genre,String assurance,String num_file,String wilaya) {
		this.id=id;
		this.nom=nom;
		this.prenom=prenom;
		this.date_nais=date_nais;
		this.tel=tel;
		this.email=email;
		this.genre=genre;
		this.assurance=assurance;
		this.num_file=num_file;
		this.wilaya=wilaya;
	}
	
	public Patient(int id,String nom,String prenom,String date_nais,String adresse,String tel,String email,String genre,
			String assurance,String num_file,String date_abonnement,String wilaya) {
		this.id=id;
		this.nom=nom;
		this.prenom=prenom;
		this.date_nais=date_nais;
		this.tel=tel;
		this.email=email;
		this.genre=genre;
		this.assurance=assurance;
		this.num_file=num_file;
		this.date_abonnement=date_abonnement;
		this.wilaya=wilaya;
	}
	public String getWilaya() { return wilaya; }
	public void setWilaya(String wilaya) { this.wilaya = wilaya; }
	public String getNum_file() { return num_file; }
	public void setNum_file(String num_file) { this.num_file = num_file;}
	public String getDate_abonnement() { return date_abonnement; }
	public void setDate_abonnement(String date_abonnement) { this.date_abonnement = date_abonnement; }
	public int getId() { return id;}
	public void setId(int id) { this.id = id; }
	public String getNom() { return nom;}
	public void setNom(String nom) {	this.nom = nom;}
	public String getPrenom() { return prenom;}
	public void setPrenom(String prenom) {this.prenom = prenom;}
	public String getDate_nais() {return date_nais;}
	public void setDate_nais(String date_nais) {this.date_nais = date_nais;}
	public String getAdresse() {return adresse;}
	public void setAdresse(String adresse) {	this.adresse = adresse;}
	public String getTel() {	return tel;}
	public void setTel(String tel) {	this.tel = tel;}
	public String getEmail() {return email;}
	public void setEmail(String email) {this.email = email;}
	public String getGenre() {return genre;}
	public void setGenre(String genre) {this.genre = genre;}
	public String getAssurance() {return assurance;}
	public void setAssurance(String assurance) {this.assurance = assurance;}
}