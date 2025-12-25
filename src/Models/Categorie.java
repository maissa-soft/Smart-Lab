package Models;

public class Categorie{
	private String nomCategorie,description;
	private int id;
	public Categorie(int id,String nomCategorie,String description) {
		this.id=id;
		this.nomCategorie=nomCategorie;
		this.description=description;
	}
	public String getNomCategorie() { return nomCategorie; }
	public void setNomCategorie(String nomCategorie) { this.nomCategorie = nomCategorie; }
	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }
	public int getId() { return id; }
	public void setId(int id) { this.id = id; }	
}