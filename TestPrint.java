package com.jframes;
import java.awt.print.*;
import java.awt.*;
import java.util.*;
import com.beans.*;
import com.databaseManager.DatabaseManager;

public class TestPrint{
    
    
    TestPrint(Vector v, int customerId){
        
         try{
                Book book = new Book ();
	    			
                Paper paper=new Paper();
                PageFormat pageFormat=getPageFormat(paper);
            	
                AdmissionListDocument document=new AdmissionListDocument(v,customerId);

                book.append (document, pageFormat);
			

                PrinterJob printJob=PrinterJob.getPrinterJob();

                printJob.setPageable(book);
		
                if(printJob.printDialog())printJob.print();

    }catch(Exception e){
      e.printStackTrace();
    } 
        
    }// end of constructor.
    
   
 private static PageFormat getPageFormat(Paper paper){

    PageFormat pageFormat = new PageFormat ();

    paper.setSize(8.3*72,11.1*72);//width,height

	double LEFT=1*72; 
	double TOP=1*72;
	double RIGHT=1*72;
	double BOTTOM=1*72;

	double WIDTH=paper.getWidth() - (LEFT+RIGHT);
	double HEIGHT=paper.getHeight()- (TOP+BOTTOM);

    paper.setImageableArea(LEFT,TOP,WIDTH,HEIGHT);

    pageFormat.setPaper(paper);
  
    pageFormat.setOrientation (PageFormat.PORTRAIT);//PageFormat.LANDSCAPE

    return pageFormat;
  }
}//end class

class AdmissionListDocument extends Component implements Printable{
    Vector v;
    int customerId;
    
    AdmissionListDocument(Vector v, int customerId){
        this.v=v;
        this.customerId=customerId;
    }
     
    public int print (Graphics g, PageFormat pageFormat, int page) {

		Graphics2D g2d = (Graphics2D) g;
		g2d.translate (pageFormat.getImageableX (), pageFormat.getImageableY ());

		int x=150;
		int y=15;

		//y+=pageFormat.getImageableY ();
		g2d.setColor(Color.black);

		Font font = new Font ("arial", Font.PLAIN, 20);
		g2d.setFont(font);
	
		String bakeryName="BLACK AND WHITE  BAKERS";
                String branchName="QASIMABAD HYDERBAD";
                
                String date = new Date().toString();
                
                g2d.drawString(bakeryName, x,y);
                g2d.drawString(branchName, x+45,y+20);
                x=45;
                y=50;
                
                
                
                font = new Font ("arial", Font.BOLD, 15);
		g2d.setFont(font);
                g2d.drawString("BILL ID: "+customerId, x,y);
                
                y+=30;
               
                font = new Font ("arial", Font.PLAIN, 15);
		g2d.setFont(font);
                g2d.drawString("Name: Walking Customer", x,y);
                
                y+=30;
                
                java.util.Date currentDate = new java.util.Date();
                long time = currentDate.getTime();
                java.sql.Date sqlDate = new java.sql.Date(time);
                
                font = new Font ("arial", Font.PLAIN, 15);
		g2d.setFont(font);
                g2d.drawString("Date: "+sqlDate, x,y);
                
                y+=30;
                
                font = new Font ("arial", Font.BOLD, 16);
		g2d.setFont(font);
                g2d.drawString("Items", x,y);
                
                y+=30;
                
                
                font = new Font ("arial", Font.PLAIN, 15);
		g2d.setFont(font);
                int j=0;
                
                int price=0;
                for(int i=0; i<v.size(); i++){
                    ProductBean bean = (ProductBean) v.elementAt(i);
                    price+=bean.getPrice();    
                    g2d.drawString(++j+"."+bean.getProdName(), x,y);
                    y+=30;
                    
                }
                
                y+=30;
                font = new Font ("arial", Font.PLAIN, 15);
		g2d.setFont(font);
                g2d.drawString("TOTAL ITEMS: "+v.size(), x,y);
                
                y+=30;
                font = new Font ("arial", Font.PLAIN, 15);
		g2d.setFont(font);
                g2d.drawString("TOTAL PRICE: "+price, x,y);
                
//                g2d.drawString("BranchName:"+branchName,0,10);
//	        g2d.drawString("Customer Name :"+cname.getCustomerName(), 0,50);
//                g2d.drawString("Date :"+date,0,100);
//                g2d.drawString ("Product :"+((ProductBean)v.elementAt(0)).getProdName(), 10,10);
//          
					
		return this.PAGE_EXISTS;
 }//end method
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}//end class
