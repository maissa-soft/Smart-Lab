package Models;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.*;
import org.json.JSONObject;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SQLMethods {
	
    public static void main(String[] args) throws SQLException {
    	/*try { call_me(); } 
    	catch (Exception e) { e.printStackTrace(); }*/
    	DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
    	 //obtenir la date courante
    	 Date date = new Date();
    	 System.out.println(format.format(date));
    }
    
    public static void setConnection() {
	    url="jdbc:mysql://localhost:3306/"+nom_bd+"?useTimezone=true&serverTimezone=UTC";
	    try {
	    	con=DriverManager.getConnection(url,user,mot_pass);
            //if(con!=null){ System.out.println("connection ok");}
	    } catch (SQLException e) { e.printStackTrace();System.out.println("connection pas ok");}
	}
    
	public static boolean RunSqlCom(String SQLStatement) {
	    try{//methode d'insertion.
	        setConnection();
	        stI=con.createStatement();  
            stI.execute(SQLStatement);
	        con.close();    	
		    return true;
	    }catch(Exception e) {	
	    	e.printStackTrace();  System.out.println(e.getMessage()+"\npad d'insertion"); return false;
	    }
	} 
    
	public static ResultSet select(String req){
	    setConnection();
	    try {
	    	Statement statement = con.createStatement(ResultSet.TYPE_FORWARD_ONLY,ResultSet.CONCUR_READ_ONLY); 
	    	ResultSet resultat = statement.executeQuery(req); 
 		    return resultat;
         } catch (SQLException e) {
        	 e.printStackTrace();
	         return null;
	     }
	}	

	private static String nom_bd="Smart-Lab";
	private static String url;
	private static String user="root";
	private static String mot_pass="";
	private static Connection con;
	private static Statement stI=null;
	
	public static void call_me() throws Exception {
		/*String url = "http://httpbin.org/ip";
        URL obj = new URL(url);
        HttpURLConnection con = (HttpURLConnection) obj.openConnection();
        // optional default is GET
        con.setRequestMethod("GET");
        //add request header
        con.setRequestProperty("User-Agent", "Mozilla/5.0");
        int responseCode = con.getResponseCode();
        System.out.println("\nSending 'GET' request to URL : " + url);
        System.out.println("Response Code : " + responseCode);
        BufferedReader in = new BufferedReader(
                new InputStreamReader(con.getInputStream()));
        String inputLine;
        StringBuffer response = new StringBuffer();
        while ((inputLine = in.readLine()) != null) {
        	response.append(inputLine);
        }
        in.close();
        
        //print in String
        System.out.println(response.toString());
        
        //Read JSON response and print
        JSONObject myResponse = new JSONObject(response.toString());
        System.out.println("result after Reading JSON Response");
        System.out.println("origin- "+myResponse.getString("origin"));*/
		
		String url = "https://yesno.wtf/api";
        URL obj = new URL(url);
        HttpURLConnection con = (HttpURLConnection) obj.openConnection();
        // optional default is GET
        con.setRequestMethod("GET");
        //add request header
        con.setRequestProperty("User-Agent", "Mozilla/5.0");
        int responseCode = con.getResponseCode();
        System.out.println("\nSending 'GET' request to URL : " + url);
        System.out.println("Response Code : " + responseCode);
        BufferedReader in = new BufferedReader(
                new InputStreamReader(con.getInputStream()));
        String inputLine;
        StringBuffer response = new StringBuffer();
        while ((inputLine = in.readLine()) != null) {
        	response.append(inputLine);
        }
        in.close();
        
        //print in String
        System.out.println(response.toString());
        
        //Read JSON response and print
        JSONObject myResponse = new JSONObject(response.toString());
        System.out.println("result after Reading JSON Response");
        System.out.println("origin- "+myResponse.getString("image"));
	}
}