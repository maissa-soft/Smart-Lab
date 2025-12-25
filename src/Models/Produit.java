package Models;

public class Produit {
	private String nom,type,category;
	private int id,quantMin,quantStock;
	private float prix;
	
	public Produit(int id,String nom, String type,String category,int quantMin,int quantStock,float prix) {
		this.id=id;
		this.nom=nom;
		this.type=type;
		this.category=category;
		this.quantMin=quantMin;
		this.quantStock=quantStock;
		this.prix=prix;
	}
	
	public String getNom() {	return nom;}
	public void setNom(String nom) {	this.nom = nom;}
	public String getType() {	return type;}
	public void setType(String type) {	this.type = type;}
	public String getCategory() {	return category;}
	public void setCategory(String category) {	this.category = category;}
	public int getId() {		return id;}
	public void setId(int id) {	this.id = id;}
	public int getQuantMin() {return quantMin;}
	public void setQuantMin(int quantMin) { this.quantMin = quantMin; }
	public int getQuantStock() { return quantStock; }
	public void setQuantStock(int quantStock) { this.quantStock = quantStock; }
	public float getPrix() {return prix;}
	public void setPrix(float prix) {this.prix = prix;}
}