package Controllers.CreatePdfFiles;
import java.io.*;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import Models.*;
import Controllers.Mails.*;

public class CreatePdfFile{
	public CreatePdfFile(DemandeTest d) {	
		Document document=new Document();
		String path="E:demandeAnalyse"+d.getId()+".pdf";		
		try {       
    	    PdfWriter.getInstance(document, new FileOutputStream(path));
    	    document.open();
    	    
    	    Paragraph parLinge=new Paragraph();
    	    Font font=new Font(Font.FontFamily.HELVETICA,12,Font.BOLD,BaseColor.BLACK);
    	    parLinge.add(new Phrase(Chunk.NEWLINE));
    	    parLinge.add(new Phrase("----------------------------------------------------------------------------------------------------------------------------",font));
    	    parLinge.setAlignment(Element.ALIGN_CENTER);  
    	    parLinge.add(new Phrase(Chunk.NEWLINE));parLinge.add(new Phrase(Chunk.NEWLINE));  
    	    
    	    Header(document);
    	    document.add(parLinge);
    	    InfoPatient(d,document);
    		document.add(parLinge);
    		Resultat(d,document);
    		Validation(d,document);
    		document.add(parLinge);
    	    Footer(document);   	    
    		document.close();
    	    java.awt.Desktop.getDesktop().open(new File("E:demandeAnalyse"+d.getId()+".pdf"));
        
		}catch(Exception ex) {ex.printStackTrace(); }
	}
	
	private void InfoPatient(DemandeTest d,Document document) {
		float twocol=800f,twocol150=800f,twocolmnWidth[]={twocol,twocol150},threocol=190f,fullwidth[]={threocol+3};
		Paragraph par=new Paragraph();
		PdfPTable tableInfo = new PdfPTable(twocolmnWidth);
		try {
			document.add(new Paragraph());
			PdfPCell cell1=new PdfPCell(new Phrase("Informations Patient"));cell1.setBorder(0);tableInfo.addCell(cell1);
					
			PdfPTable nestedtable=new PdfPTable(new float[] {twocol150});
			        	        	
	    	ResultSet patient=SQLMethods.select("SELECT file_number,first_name,last_name,email,tel,birthday,insurance_number "
					+ "from demande_test d,patient p  where d.idPatient=p.id and d.id="+d.getId());
			try {
				while (patient.next()){
					par=new Paragraph(patient.getString(2)+" "+patient.getString(3)+", Née le : "+patient.getString(6));
					PdfPCell cellN1=new PdfPCell(new Phrase(patient.getString(2)+" "+patient.getString(3)));cellN1.setBorder(0);nestedtable.addCell(cellN1);
					PdfPCell cellVN1=new PdfPCell(new Phrase("Né le : "+patient.getString(6)));cellVN1.setBorder(0);nestedtable.addCell(cellVN1);
					PdfPCell cellN2=new PdfPCell(new Phrase("Prélèvement du: "+d.getDate()));cellN2.setBorder(0);nestedtable.addCell(cellN2);
				}
			}catch(Exception e) { e.printStackTrace(); }
			
			PdfPCell cell2=new PdfPCell(nestedtable);cell2.setBorder(0);tableInfo.addCell(cell2);document.add(tableInfo);
		}catch(Exception ex) { ex.printStackTrace();}
	}
	
	private void Resultat(DemandeTest d,Document document) {
		
		float firstcol=400f,secondcol=150f,thirdcol=150f,fourthcol=250f;
		float twocolmnWidth[]={firstcol,secondcol,thirdcol,fourthcol};
		PdfPTable table = new PdfPTable(twocolmnWidth);table.getDefaultCell().setBorder(0);
		
		PdfPCell testCell=new PdfPCell(new Phrase());testCell.setBorder(0);table.addCell(testCell);
		PdfPCell resultatsCell=new PdfPCell(new Phrase("Resultats"));resultatsCell.setBorder(0);table.addCell(resultatsCell);
		PdfPCell unitesCell=new PdfPCell(new Phrase("Unites"));unitesCell.setBorder(0);table.addCell(unitesCell);
		PdfPCell valeursCell=new PdfPCell(new Phrase("Références"));valeursCell.setBorder(0);table.addCell(valeursCell);
		table.setHorizontalAlignment(Element.ALIGN_CENTER);
		
		try {
			ResultSet liste_tests=SQLMethods.select("SELECT test,resultat,libelle,min,max FROM resultat r,liststests l,"
					+ "test t,unite u where r.idListsTests=l.id and t.id=l.idTest and u.id=t.unite and idDemandeTests="+d.getId());
			while (liste_tests.next()) { 
				table.addCell(liste_tests.getString(1)); 
				
				if((liste_tests.getFloat(5)!=0)&&(liste_tests.getFloat(4)!=0)) {
					if((liste_tests.getFloat(2)<liste_tests.getFloat(4))||(liste_tests.getFloat(2)>liste_tests.getFloat(5))) {
						Paragraph parVal=new Paragraph();
					    Font font=new Font(Font.FontFamily.HELVETICA,14,Font.BOLD,BaseColor.RED);
					    parVal.add(new Phrase(liste_tests.getFloat(2)+"",font));
						table.addCell(parVal);
					}else {
						table.addCell(liste_tests.getFloat(2)+"");
					}
				}else {
					if(liste_tests.getFloat(5)!=0) {
						if(liste_tests.getFloat(2)>liste_tests.getFloat(5)) { 
							Paragraph parVal=new Paragraph();
						    Font font=new Font(Font.FontFamily.HELVETICA,14,Font.BOLD,BaseColor.RED);
						    parVal.add(new Phrase(liste_tests.getFloat(2)+"",font));
							table.addCell(parVal);
						}else { table.addCell(liste_tests.getFloat(2)+"");}
					}else if (liste_tests.getFloat(2)<liste_tests.getFloat(4)) { 
						Paragraph parVal=new Paragraph();
					    Font font=new Font(Font.FontFamily.HELVETICA,14,Font.BOLD,BaseColor.RED);
					    parVal.add(new Phrase(liste_tests.getFloat(2)+"",font));
						table.addCell(parVal);
					}else { table.addCell(liste_tests.getFloat(2)+""); }
				}				
				table.addCell(liste_tests.getString(3));
				table.addCell(liste_tests.getFloat(4)+" - "+liste_tests.getFloat(5)+"");
			}
			document.add(table);
		}catch(Exception e) { e.printStackTrace(); }
	}
	
	private void Validation(DemandeTest d,Document document) {
		try {
			Paragraph parVal=new Paragraph();
		    Font font=new Font(Font.FontFamily.HELVETICA,10,Font.NORMAL,BaseColor.BLACK);
		    parVal.add(new Phrase(Chunk.NEWLINE));parVal.add(new Phrase(Chunk.NEWLINE));
		    parVal.add(new Phrase("Résultat validé par : xxx xxx xxx",font));
		    parVal.setAlignment(Element.ALIGN_RIGHT);  
		    parVal.add(new Phrase(Chunk.NEWLINE));parVal.add(new Phrase(Chunk.NEWLINE));
		    document.add(parVal); 
		    
		    Image cachet=Image.getInstance("C:\\Users\\User\\eclipse-workspace\\Smart-Lab\\src\\Publique\\index.png");
		    float colVide=550f,colImage=100f,Width[]= {colVide,colImage};
			PdfPTable tableCachet=new PdfPTable(Width);
			PdfPCell cellV=new PdfPCell(new Phrase());cellV.setBorder(0);tableCachet.addCell(cellV);
			PdfPCell cell=new PdfPCell(cachet);cell.setBorder(0);cell.setFixedHeight(60);tableCachet.addCell(cell);
			document.add(tableCachet);
		}catch(Exception e) { e.printStackTrace(); }
	}
	
	private void Footer(Document document) {
		try {
			Paragraph parFot=new Paragraph();
		    Font font=new Font(Font.FontFamily.HELVETICA,10,Font.NORMAL,BaseColor.BLACK);
		    parFot.add(new Phrase("Adresse de laboratoire",font));
		    parFot.setAlignment(Element.ALIGN_CENTER);  
		    parFot.add(new Phrase(Chunk.NEWLINE));
		    parFot.setPaddingTop(100);
		    document.add(parFot);
		}catch(Exception e) {e.printStackTrace();}
	}
	
	private void Header(Document document) {
		try {
			HeaderLab(document);
			HeaderTitle(document);
			HeaderCompteRendu(document);
    	    
		}catch(Exception e) {e.printStackTrace();}
	}
	
	private void HeaderCompteRendu(Document document) {
		try {
    	    Paragraph parComp=new Paragraph();
    	    Chunk underlined = new Chunk("Compte Rendu d'Analyses Médicales");
    	    underlined.setUnderline(0.5f, -2f);
    	    Font font=new Font(Font.FontFamily.HELVETICA,10,Font.BOLD,BaseColor.BLACK);
    	    parComp=new Paragraph();
    	    //parComp.add(new Paragraph("Compte Rendu d'Analyses Médicales",font));
    	    parComp.add(underlined);
    	    parComp.setAlignment(Element.ALIGN_CENTER);
    	    parComp.add(new Phrase(Chunk.NEWLINE));
    	    document.add(parComp);
		}catch(Exception e) {e.printStackTrace();}
	}
	
	private void HeaderTitle(Document document) {
		try {
			SimpleDateFormat formater = null;
    	    Date aujourdhui = new Date();
    	    formater = new SimpleDateFormat("dd/MM/YYYY");
    	    //System.out.println(formater.format(aujourdhui));    	    
    	    
    	    Paragraph parImp=new Paragraph();
    	    Font font=new Font(Font.FontFamily.HELVETICA,10,Font.NORMAL,BaseColor.BLACK);
    	    parImp.add(new Phrase("Imprimé le: "+formater.format(aujourdhui),font));
    	    parImp.setAlignment(Element.ALIGN_RIGHT);  
    	    parImp.add(new Phrase(Chunk.NEWLINE));
    	    document.add(parImp);
		}catch(Exception e) {e.printStackTrace();}
	}
	
	private void HeaderLab(Document document) {
		try {
			Font font=new Font(Font.FontFamily.HELVETICA,16,Font.BOLD,BaseColor.BLACK);
    	    Paragraph parLab=new Paragraph();
    	    parLab.add(new Phrase("LABORATOIRE D'ANALYSES MEDICALES MEISSA-LAB",font));
    	    parLab.setAlignment(Element.ALIGN_CENTER);
    	    parLab.add(new Phrase(Chunk.NEWLINE));//sauter la ligne
    	    document.add(parLab);
    	    
    	    Paragraph parDoc=new Paragraph();
    	    font=new Font(Font.FontFamily.HELVETICA,10,Font.NORMAL,BaseColor.BLACK);
    	    parDoc.add(new Phrase("Dr xxx xxx SPECIALISTE EN xxxxxxxxxxx",font));
    	    parDoc.setAlignment(Element.ALIGN_CENTER);
    	    parDoc.add(new Phrase(Chunk.NEWLINE));
    	    document.add(parDoc);
    	    
    	    Paragraph parDip=new Paragraph();
    	    parDip.add(new Phrase("DIPLOME DE xxx xxx xxxxxxxxxx",font));
    	    parDip.setAlignment(Element.ALIGN_CENTER);
    	    parDip.add(new Phrase(Chunk.NEWLINE));parDip.add(new Phrase(Chunk.NEWLINE));
    	    document.add(parDip);
    	    
		}catch(Exception e) {e.printStackTrace();}
	}
}