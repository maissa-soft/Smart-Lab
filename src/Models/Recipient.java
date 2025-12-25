package Models;

public class Recipient{
	private String type,description,couleur;
	private int id;
	public Recipient(int id,String type,String description,String couleur) {
		this.id=id;
		this.type=type;
		this.couleur=couleur;
		this.description=description;
	}
	public String getCouleur() { return couleur; }
	public void setCouleur(String couleur) { this.couleur = couleur; }
	public String getType() { return type; }
	public void setType(String type) { this.type = type; }
	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }
	public int getId() { return id; }
	public void setId(int id) { this.id = id; }	
}