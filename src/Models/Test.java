package Models;

public class Test {
	private String test,alias,catégorie,sous_catégorie,unite,valeur_references,type_recipient,type_echantillon;
	private float prix,min,max;
	private int id;
	public Test(int id,String test,String alias,String catégorie,String sous_catégorie,String unite,String valeur_references,
			String type_recipient, float prix,String type_echantillon,float min,float max) {
		this.id=id;
		this.test=test;
		this.alias=alias;
		this.catégorie=catégorie;
		this.sous_catégorie=sous_catégorie;
		this.unite=unite;
		this.valeur_references=valeur_references;
		this.type_recipient=type_recipient;
		this.prix=prix;
		this.min=min;
		this.max=max;
		this.type_echantillon=type_echantillon;
	}
	
	public Test(int id,String test,String alias,String catégorie,String sous_catégorie,String unite,String valeur_references,
			String type_recipient, float prix,String type_echantillon) {
		this.id=id;
		this.test=test;
		this.alias=alias;
		this.catégorie=catégorie;
		this.sous_catégorie=sous_catégorie;
		this.unite=unite;
		this.valeur_references=valeur_references;
		this.type_recipient=type_recipient;
		this.prix=prix;
		this.type_echantillon=type_echantillon;
	}
	public float getMin() {	return min;}
	public void setMin(float min) {	this.min = min;}
	public float getMax() {	return max;}
	public void setMax(float max) {	this.max = max;}
	public String getType_echantillon() {	return type_echantillon;}
	public void setType_echantillon(String type_echantillon) {	this.type_echantillon = type_echantillon;}
	public String getTest() {	return test;}
	public void setTest(String test) {	this.test = test;}
	public String getAlias() {	return alias;}
	public void setAlias(String alias) {	this.alias = alias;}
	public String getCatégorie() {	return catégorie;}
	public void setCatégorie(String catégorie) {	this.catégorie = catégorie;}
	public String getSous_catégorie() {	return sous_catégorie;}
	public void setSous_catégorie(String sous_catégorie) {this.sous_catégorie = sous_catégorie;}
	public String getUnite() {	return unite;}
	public void setUnite(String unite) {	this.unite = unite;}
	public String getValeur_references() {	return valeur_references;}
	public void setValeur_references(String valeur_references) {	this.valeur_references = valeur_references;}
	public String getType_recipient() {	return type_recipient;}
	public void setType_recipient(String type_recipient) {	this.type_recipient = type_recipient;}
	public float getPrix() {	return prix;}
	public void setPrix(float prix) {this.prix = prix;}
	public int getId() {return id;}
	public void setId(int id) {this.id = id;}
}