package Models;

public class TypeEchantillon{
	private String nom,description,unite;
	private float vol_min;
	private int id;
	public TypeEchantillon(int id,String nom,String description,String unite,float vol_min) {
		this.id=id;
		this.nom=nom;
		this.description=description;
		this.unite=unite;
		this.vol_min=vol_min;
	}
	public String getNom() { return nom;}
	public void setNom(String nom) { this.nom = nom;}
	public int getId() { return id; }
	public void setId(int id) {this.id = id;}
	
	public String getDescription() { return description;}
	public void setDescription(String description) { this.description = description;}
	public String getUnite() { return unite; }
	public void setUnite(String unite) {this.unite = unite;}
	public float getVol_min() { return vol_min; }
	public void setVol_min(float vol_min) { this.vol_min = vol_min; }	
}