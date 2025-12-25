package Models;

public class Employe {
	private int id;
	private String nom,prenom,email,tel,type,pseudo,password,code,address;
	
	public Employe(int id,String nom,String prenom,String email,String tel,String type,String pseudo,String password,String code,String address) {
		this.id=id;
		this.nom=nom;
		this.prenom=prenom;
		this.email=email;
		this.tel=tel;
		this.type=type;
		this.pseudo=pseudo;
		this.password=password;
		this.code=code;
		this.address=address;
	}
	public int getId() {return id;}
	public void setId(int id) {this.id = id;}
	public String getNom() {return nom;}
	public void setNom(String nom) {this.nom = nom;}
	public String getPrenom() {return prenom;}
	public void setPrenom(String prenom) {this.prenom = prenom;}
	public String getEmail() {return email;}
	public void setEmail(String email) {this.email = email;}
	public String getTel() {return tel;}
	public void setTel(String tel) {this.tel = tel;}
	public String getType() {return type;}
	public void setType(String type) {this.type = type;}
	public String getPseudo() {return pseudo;}
	public void setPseudo(String pseudo) {this.pseudo = pseudo;}
	public String getPassword() {return password;}
	public void setPassword(String password) {this.password = password;}
	public String getCode() {return code;}
	public void setCode(String code) {this.code = code;}
	public String getAddress() { return address;}
	public void setAddress(String address) {this.address = address;}
}