package Controllers.Mails;
import java.io.File;
import java.util.*;
import javax.mail.*;
import javax.mail.internet.*;
import javax.mail.internet.MimeMessage;

public class SendEmail {
	public static String reciver,myAccountEmail="missor49@gmail.com",password="gqljocrvbfqmazug",nomfile;
	
	public static void main(String[] args) {
		System.out.println("preparing message ....");	
		sendFromGMail("Resultat d'analyses, Laboratoire MeissaLAB","ok");
		System.out.println("message sent successfully....");
	}
	  public static void sendFromGMail(String from, String pass, String[] to, String subject, String body) {
		  Properties props = System.getProperties();
		  String host = "smtp.gmail.com";
		  props.put("mail.smtp.starttls.enable", "true");
		  props.put("mail.smtp.ssl.trust", host);
		  props.put("mail.smtp.user", from);
		  props.put("mail.smtp.password", pass);
		  props.put("mail.smtp.port", "587");
		  props.put("mail.smtp.auth", "true");
		  
		  Session session = Session.getDefaultInstance(props);
		  MimeMessage message = new MimeMessage(session);
		  try {
			  message.setFrom(new InternetAddress(from));
		      InternetAddress[] toAddress = new InternetAddress[to.length];
		      // To get the array of addresses
		      for( int i = 0; i < to.length; i++ ) { toAddress[i] = new InternetAddress(to[i]); }
		      for( int i = 0; i < toAddress.length; i++) { message.addRecipient(Message.RecipientType.TO, toAddress[i]); }
		      message.setSubject(subject);
		      message.setText(body);
		      Transport transport = session.getTransport("smtp");
		      transport.connect(host, from, pass);
		      transport.sendMessage(message, message.getAllRecipients());
		      transport.close();
		  }
		  catch (AddressException ae) {  ae.printStackTrace(); }
		  catch (MessagingException me) {  me.printStackTrace(); }
	 }
	  
	 public static void sendFromGMail(String subject, String body) {
		  Properties props = System.getProperties();
		  String host = "smtp.gmail.com";
		  props.put("mail.smtp.starttls.enable", "true");
		  props.put("mail.smtp.ssl.trust", host);
		  props.put("mail.smtp.user", myAccountEmail);
		  props.put("mail.smtp.password", password);
		  props.put("mail.smtp.port", "587");
		  props.put("mail.smtp.auth", "true");
		  
		  Session session = Session.getDefaultInstance(props);
		  MimeMessage message = new MimeMessage(session);
		  MimeMultipart result=new MimeMultipart();
		  MimeBodyPart attachment=new MimeBodyPart();
		  MimeBodyPart messageBody=new MimeBodyPart();
		  try {
			  attachment.attachFile(new File(nomfile));
			  messageBody.setContent("<h1>Resultat d'analyses médicales de patient "+body+"</h1>","text/html");
			  result.addBodyPart(attachment);
			  result.addBodyPart(messageBody);
		  } catch (Exception e) {e.printStackTrace();} 
		  
		  try {
			  message.setFrom(new InternetAddress(myAccountEmail));
		      InternetAddress[] toAddress = new InternetAddress[1];
		      // To get the array of addresses
		      for( int i = 0; i < 1; i++ ) { toAddress[i] = new InternetAddress(reciver); }
		      for( int i = 0; i < toAddress.length; i++) { message.addRecipient(Message.RecipientType.TO, toAddress[i]); }
		      message.setSubject(subject);
		      //message.setText(body);
		      message.setContent(result);
		      Transport transport = session.getTransport("smtp");
		      transport.connect(host, myAccountEmail, password);
		      transport.sendMessage(message, message.getAllRecipients());
		      transport.close();
		  }
		  catch (Exception ae) {  ae.printStackTrace(); }
	 }
}