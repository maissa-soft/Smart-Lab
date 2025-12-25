package Models;

public class Equipement{
	private int id;
	private String nom,modele,num_serie,description,dateAchat, active,fabricant;
	
	public Equipement(int id,String nom,String modele,String num_serie,String description,
			String active,String dateAchat,String fabricant) {
		this.id=id;
		this.nom=nom;
		this.modele=modele;
		this.num_serie=num_serie;
		this.description=description;
		this.active=active;
		this.dateAchat=dateAchat;
		this.fabricant=fabricant;
	}

	public int getId() { return id; }
	public void setId(int id) {this.id = id;}
	public String getNom() {return nom;}
	public void setNom(String nom) {this.nom = nom;}
	public String getModele() {return modele;}
	public void setModele(String modele) {this.modele = modele;}
	public String getNum_serie() {return num_serie;}
	public void setNum_serie(String num_serie) {this.num_serie = num_serie;}
	public String getDescription() {return description;}
	public void setDescription(String description) {this.description = description;}
	public String getDateAchat() {return dateAchat;}
	public void setDateAchat(String dateAchat) {this.dateAchat = dateAchat;}
	public String getActive() {return active;}
	public void setActive(String active) {this.active = active;}
	public String getFabricant() { return fabricant; }
	public void setFabricant(String fabricant) { this.fabricant = fabricant; }
}