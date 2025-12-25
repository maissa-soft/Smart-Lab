package Models;

public class ProduitEntre {
	private String dateEntre,dateExp;
	private int id,id_produit,quantity;
	public ProduitEntre(int id,String dateEntre,int id_produit,int quantity,String dateExp) {
		this.id=id;
		this.dateEntre=dateEntre;
		this.id_produit=id_produit;
		this.quantity=quantity;
		this.dateExp=dateExp;
	}
	
	public String getDateEntre() {	return dateEntre;}
	public void setDateEntre(String nom) {	this.dateEntre = nom;}
	public String getDateExp() {	return dateExp;}
	public void setDateExp(String dateExp) {	this.dateExp = dateExp;}
	public int getId() {		return id;}
	public void setId(int id) {	this.id = id;}
	public int getIdProduit() {return id_produit;}
	public void setIdProduit(int id_produit) { this.id_produit = id_produit; }
	public int getQuantity() { return quantity; }
	public void setQuantity(int quantity) { this.quantity = quantity; }
}