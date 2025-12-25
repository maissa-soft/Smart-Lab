package Models;

public class Unite {
	private String libelle;
	private int id;
	public Unite(int id,String libelle) {
		this.id=id;
		this.libelle=libelle;
	}
	public String getLibelle() {
		return libelle;
	}
	public void setLibelle(String libelle) {
		this.libelle = libelle;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	
}
