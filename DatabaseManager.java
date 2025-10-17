/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.databaseManager;

//import BakeryBean.*;
import com.beans.*;
import com.beans.UserBean;
import java.sql.*;
import java.util.Vector;




/**
 *
 * @author HP
 */
public class DatabaseManager {
    
    
    
    private static Connection con;
    
    static {
        
        try{
            
            init();
            
        }catch(Exception e){
            e.printStackTrace();
            
        }
        
    }// end of  static block.

    private static void init() throws Exception{

        Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
        String path="C:\\Users\\MUKHTIAR ALI CHANDIO\\Documents\\NetBeansProjects\\BakeryShop\\shop (1).accdb";
        String url="jdbc:ucanaccess://"+path;
        con = DriverManager.getConnection(url);
        System.out.println("Conntion Established");
        
    }// end of static init method .
   
    public  static Vector getProductCategory( )throws Exception{
      
        
       String query="select * from Product_Category";
       System.out.println("Query:"+query);
       Statement st=null;
       ResultSet result=null;
       
       
       
   
       try{
            st=con.createStatement();
            result=st.executeQuery(query);
            Vector v=new Vector();
         
            while(result.next()){
               
                ProductCategoryBean bean=new ProductCategoryBean();
                
                bean.setProdCatId(result.getInt("prod_cat_id"));
                bean.setProdCatName(result.getString("prod_cat_name"));
                bean.setRemarks(result.getString("remarks"));
                       
              v.addElement(bean);
              
            }// end of while loop.
            
          return v;
           
       }finally{
           if(result!=null)result.close();
           if(st!=null)st.close();
       }
     }// end of getProductCategory Mehtod.
    
 public static Vector getProduct(int prodCatId)throws Exception{

       String query="Select * from  Product where prod_cat_id="+prodCatId;
       System.out.println("Query:"+query);
       Statement st=null;
       ResultSet result=null;
       try{
           
           st=con.createStatement();
           result=st.executeQuery(query);
           
            Vector v=new Vector();
            
            while(result.next()){
               
                ProductBean bean=new ProductBean();
               
                bean.setProdCatId(result.getInt("prod_cat_id"));
                bean.setProdId(result.getInt("prod_id"));
                bean.setPrice(result.getInt("price"));
                bean.setProdName(result.getString("prod_name"));
                bean.setRemarks(result.getString("remarks"));
                
              v.addElement(bean);
                
            }// end of while loop.
            
          return v;
           
       }finally{
           if(result!=null)result.close();
           if(st!=null)st.close();
       }
}// end of getProduct method. 
    
 public static Vector getProductByName(int prodCatId, String productName)throws Exception{

       String query="Select * from  Product where prod_cat_id="+prodCatId+" and prod_name like '"+productName+"%'";
       System.out.println("Query:"+query);
       Statement st=null;
       ResultSet result=null;
       try{
           
           st=con.createStatement();
           result=st.executeQuery(query);
           
            Vector v=new Vector();
            
            while(result.next()){
               
                ProductBean bean=new ProductBean();
               
                bean.setProdCatId(result.getInt("prod_cat_id"));
                bean.setProdId(result.getInt("prod_id"));
                bean.setPrice(result.getInt("price"));
                bean.setProdName(result.getString("prod_name"));
                bean.setRemarks(result.getString("remarks"));
                
              v.addElement(bean);
                
            }// end of while loop.
            
          return v;
           
       }finally{
           if(result!=null)result.close();
           if(st!=null)st.close();
       }
        
        
        
        
        
}// end of getProduct Database Sorting method.it is used for salebookframe. 
 
 
 
 public static Vector getProductByNameTwo(int prodCatId, String productName)throws Exception{

       String query="Select * from  Product where prod_cat_id="+prodCatId+" and prod_name like '"+productName+"%'";
       System.out.println("Query:"+query);
       Statement st=null;
       ResultSet result=null;
       try{
           
           st=con.createStatement();
           result=st.executeQuery(query);
           
            Vector v=new Vector();
            
            while(result.next()){
               
                ProductBean bean=new ProductBean();
               
                bean.setProdCatId(result.getInt("prod_cat_id"));
                bean.setProdId(result.getInt("prod_id"));
                bean.setPrice(result.getInt("price"));
                bean.setProdName(result.getString("prod_name"));
                bean.setRemarks(result.getString("remarks"));
                
              v.addElement(bean);
                
            }// end of while loop.
            
          return v;
           
       }finally{
           if(result!=null)result.close();
           if(st!=null)st.close();
       }
        
        
        
        
        
}// end of getProductName Database Sorting method. it used for purchasebook. 
 
 
 
 
 public static Vector getCustomer()throws Exception {
       
     
       String query="Select * from Customer ";  //where custmer_id="+customerId;
       System.out.println(query);
       Statement st=null;
       ResultSet result=null;
       try{
           st=con.createStatement();
           result=st.executeQuery(query);
           Vector v=new Vector();
           
           while(result.next()){       
                CustomerBean bean=new CustomerBean();
               
                System.out.println("Bean ");
                bean.setCustomerId(result.getInt("customer_id"));
                bean.setZipCode(result.getInt("zip_code"));
                bean.setCustomerName(result.getString("customer_name"));
                bean.setAddress(result.getString("address"));
                bean.setContactNumber(result.getString("contact_number"));
                bean.setCity(result.getString("city"));
                bean.setEmail(result.getString("email"));
                bean.setCountry(result.getString("country"));
                bean.setRemarks(result.getString("remarks"));
                               
              v.addElement(bean);
              
            }// end of while loop.
            
          return v;
           
       }finally{
           if(result!=null)result.close();
           if(st!=null)st.close();
       }          
}// end of static vector  getCustomer method.\
 
public static Vector getTransaction() throws Exception{
    
       
       String query="Select * from Transaction "; // where  customer_id="+customerId;
       System.out.println(query);
       
       Statement st=null;
       ResultSet result=null;
       try{
            st=con.createStatement();
            result=st.executeQuery(query);
            Vector v=new Vector();
            while(result.next()){
               
                TransactionBean bean=new TransactionBean();
               
                bean.setTransId(result.getInt("trans_id"));
                bean.setCustomerId(result.getInt("customer_id"));
                bean.setProdId(result.getInt("prod_id"));
                bean.setCardId(result.getInt("card_id"));
                bean.setDateTime(result.getDate("date_of_trans"));
                bean.setUnitPrice(result.getInt("unit_price"));
                bean.setTotalPrice(result.getInt("total_price"));
                bean.setAmountType(result.getString("amount_type"));
                bean.setTransactionType(result.getString("transaction_type"));
                bean.setRemarks(result.getString("remarks"));
                
                
                
              v.addElement(bean);
              
                
            }// end of while loop.
            
          return v;
           
       }finally{
           if(result!=null)result.close();
           if(st!=null)st.close();
       }
    
    
}// end of static vector  getTransaction method. 


 public static Vector getCreditCardCategory()throws Exception{
     
     
     String query="Select * from Credit_Card_Type";
       System.out.println(query);
       Statement st=null;
       ResultSet result=null;
       try{
           st=con.createStatement();
           result=st.executeQuery(query);
            Vector v=new Vector();
            while(result.next()){
               
                CreditCardCategoryBean bean=new CreditCardCategoryBean();
              
                bean.setTypeId(result.getInt("type_id"));
                bean.setCardName(result.getString("card_name"));
                bean.setRemarks(result.getString("remarks"));
                
                
                
              v.addElement(bean);
              
                
            }// end of while loop.
            
          return v;
           
       }finally{
           if(result!=null)result.close();
           if(st!=null)st.close();
       }
    
    
     
     
     
 }// end of static vector  getCreditCategory method
 
 public static Vector getCreditCardNumber(int typeId)throws Exception{
     
       String query="Select *  from    Credit_Card_No where type_id="+typeId;
       System.out.println(query);
       Statement st=null;
       ResultSet result=null;
       try{
           st=con.createStatement();
           result=st.executeQuery(query);
            Vector v=new Vector();
            while(result.next()){
               
                CreditCardNumberBean bean=new CreditCardNumberBean();
               
               
                bean.setTypeId(result.getInt("type_id"));
                bean.setCardId(result.getInt("card_id"));
                bean.setCardNumber(result.getInt("card_number"));
                bean.setPinCode(result.getInt("pin_code"));
                bean.setAmount(result.getInt("amount"));
                bean.setRemarks(result.getString("remarks"));
                
                
                
              v.addElement(bean);
              
                
            }// end of while loop.
            
          return v;
           
       }finally{
           if(result!=null)result.close();
           if(st!=null)st.close();
       }
    
      
 }// end of static vector  getCreditCardNumber method.
 
 public static int addProductCategory(String prodCatName, String remarks)throws Exception{

     
    String query="insert into Product_Category (prod_cat_name, remarks) values ('"+prodCatName+"','"+remarks+"')";
    
    System.out.print("Query:"+query);
    Statement st=null;
    try{
        st=con.createStatement();
        int rows=st.executeUpdate(query);
        return rows;
                
    }finally{
        if(st!=null)st.close();
    }
    
 
     
 } // end of static vector  getCreditCardNumber method.
 
 public static int addProduct(String productName, int price, int barcode, String remarks)throws Exception{
   
    String query="insert into Product(prod_name, price, barcode, remarks) values ('"+productName+"','"+price+"', '"+barcode+"', '"+remarks+"')";
    System.out.print("Query:"+query);
    Statement st=null;
     try{ 
        st=con.createStatement();
        int rows=st.executeUpdate(query);
        return rows;
                
    }finally{
        if(st!=null)st.close();
    }
    
 
     
 } // end of static vector  getCreditCardNumber method.
 
 public static int addCustomer(String customerName, String address, String city, String country, String email, String contactNo, int zipCode, String remarks)throws Exception {
     
     
    String query="insert into Customer(customer_name, address, city, country, zip_code, email, contact_number, remarks) values('"+customerName+"','"+address+"','"+city+"','"+country+"', "+zipCode+", '"+email+"','"+contactNo+"','"+remarks+"')";
    System.out.print("Query:"+query);
    Statement st=null;
    
    try{
        st=con.createStatement();
        int rows=st.executeUpdate(query);
        return rows;
                
    }finally{
        if(st!=null)st.close();
    }
    
    }
  
public static int addCustomer()throws Exception { 
    String query="insert into Customer(customer_name, address, city, country, zip_code, email, contact_number, remarks) values('Mr Walking Customer','','','',123,'','','')";
    System.out.print(query);
    Statement st=null;
    try{
        st=con.createStatement();
        int rows=st.executeUpdate(query);
        return rows;        
    }finally{
        if(st!=null)st.close();
    }
    
    }
 
 public static int getMaxCustomerId()throws Exception{
       String query="select MAX(customer_id) as cid from Customer";
       System.out.println(query);
       Statement st=null;
       ResultSet result=null;
       
       try{
           st=con.createStatement();
           result=st.executeQuery(query);
            int id=0;
            if(result.next()){   
                id=result.getInt("cid");
            }// end of while loop.     
          return id;
       }finally{
           if(result!=null)result.close();
           if(st!=null)st.close();
       }
 }
 
 
 
 public static int addTransaction(Date sqlDate, int unitPrice, int quantity, int totalPrice, String amountType, String transactionType, String remarks) throws Exception{
    
    String query="insert into Transaction(date_of_trans, unit_price, quantity, total_price, amount_type, transaction_type,  remarks) values (#"+sqlDate+"#,'"+unitPrice+"','"+quantity+"',  '"+totalPrice+"' , '"+amountType+"', '"+transactionType+"','"+remarks+"')";
    System.out.print("Query:"+query);
    Statement st=null;
    try{
        st=con.createStatement();
        int rows=st.executeUpdate(query);
        return rows;
                
    }finally{
        if(st!=null)st.close();
    }
    
     
 } // end of static vector  getCreditCardNumber method.*/

 public static int addCreaditCardCategory( String cardName, String remarks) throws Exception{
     
   String query="insert into Credit_Card_Type(card_name, remarks) values ('"+cardName+"','"+remarks+"')";
    System.out.print("Query:"+query);
    Statement st=null;
    try{
        st=con.createStatement();
        int rows=st.executeUpdate(query);
        return rows;
                
    }finally{
        if(st!=null)st.close();
    }
    
     
     
 } // end of static vector  getCreditCardNumber method.
  
 public static int addCreditCardNumber(int typeId, int cardNumber, int pinCode, int amount, String remarks)throws Exception{
    
   String query="insert into Credit_Card_No(type_id, card_number, pin_code, amount, remarks) values ("+typeId+", '"+cardNumber+"','"+pinCode+"', '"+amount+"', '"+remarks+"')";
    System.out.print("Query:"+query);
    Statement st=null;
    try{
        st=con.createStatement();
        int rows=st.executeUpdate(query);
        return rows;
                
    }finally{
        if(st!=null)st.close();
    }
    
     
 } // end of static vector  getCreditCardNumber method.
  
public static int  deleteProductCategory(int prod_cat_id)throws Exception{
    
    
     String query="delete from  Product_Category where prod_cat_id="+prod_cat_id;
     System.out.print(query);
     Statement st=null;
     try{
        st=con.createStatement();
        int rows=st.executeUpdate(query);
        return rows;
        
         
     }finally{
       
        if(st!=null)st.close();  
     }
         
}// end of static vector  getCreditCardNumber method.

public static int deleteProduct(int prodId)throws Exception{
    
    String query="delete from Product where prod_id="+prodId;
    System.out.print(query);
     Statement st=null;
     try{
           st=con.createStatement();
        int rows=st.executeUpdate(query);
        return rows;
        
         
     }finally{
       
        if(st!=null)st.close();  
     }
    
    
    
}// end of static vector  getCreditCardNumber method.

public static int deleteCustomer(int customer_id)throws Exception{
    
    String query="delete from Customer where customer_id="+customer_id;
    System.out.print(query);
     Statement st=null;
     try{
           st=con.createStatement();
        int rows=st.executeUpdate(query);
        return rows;
        
         
     }finally{
       
        if(st!=null)st.close();  
     }
    
    
    
    
    
    
}// end of static vector  getCreditCardNumber method.

public static int deleteTransaction(int trans_id)throws Exception{
    
    
    String query="delete from Transaction where trans_id="+trans_id;
    System.out.print(query);
     Statement st=null;
     try{
           st=con.createStatement();
        int rows=st.executeUpdate(query);
        return rows;
        
         
     }finally{
       
        if(st!=null)st.close();  
     }
    
    
    
}// end of static vector  getCreditCardNumber method.
    




public static int deleteCreditCardCategory(int typeId)throws Exception{
    
    String query="delete from Credit_Card_Type where type_id="+typeId;
    System.out.print(query);
     Statement st=null;
     try{
           st=con.createStatement();
        int rows=st.executeUpdate(query);
        return rows;
        
         
     }finally{
       
        if(st!=null)st.close();  
     }
    
    
    
   
    
    
}// end of static vector  getCreditCardNumber method.

public static int deleteCreditCardNo(int cardId)throws Exception{
    
    
     String query="delete from Credit_Card_No where card_id="+cardId;
    System.out.print(query);
     Statement st=null;
     try{
          st=con.createStatement();
          int rows=st.executeUpdate(query);
          
          return rows;
        
         
     }finally{
       
        if(st!=null)st.close();  
     }
    
    
  
}// end of static vector  getCreditCardNumber method.
 
 public  static int updateProductCategory(int prodCatId,String prodCatName, String remarks)throws Exception{ 
        
        String query="Update Product_Category Set prod_cat_name='"+prodCatName+"',remarks='"+remarks+"' where prod_cat_id="+prodCatId;
        System.out.print("Query:"+query);

        Statement st=null;
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;

        }finally{
            if(st!=null)st.close();
        }
    
 
 
}// end of updateProductCategory method.

 public static int updateProduct(int prodId, String prodName, int price,  int barcode, String remarks)throws Exception {
     
     
      String query="Update Product Set prod_name='"+prodName+"',price='"+price+"', barcode='"+barcode+"', remarks='"+remarks+"' where prod_id="+prodId;
        System.out.print("Query:"+query);

        Statement st=null;
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;

        }finally{
            if(st!=null)st.close();
        }
    
 
     
 }// end of updateProduct method.
 
public static int updateCustomer(int customerId, String customerName, String address, String city, String country, String email, String zipCode, String contactNo, String remarks )throws Exception{
    
     String query="Update Customer Set customer_name='"+customerName+"',address='"+address+"', city='"+city+"', country='"+country+"',zip_code='"+zipCode+"',email='"+email+"', contact_number='"+contactNo+"',remarks='"+remarks+"' where customer_id="+customerId;
        System.out.print("Query:"+query);

        Statement st=null;
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;

        }finally{
            if(st!=null)st.close();
        }
    
    
    
} // end of updateCustomer method.
public static int updateTransaction(int transId, Date sqlDate, int unitPrice, int quantity, int totalPrice, String amountType, String transactionType, String remarks)throws Exception{
    
    
     String query="Update Transaction Set date_of_trans=#"+sqlDate+"#, unit_price='"+unitPrice+"', quantity='"+quantity+"', total_price='"+totalPrice+"', amount_type='"+amountType+"', transaction_type='"+transactionType+"',   remarks='"+remarks+"' where trans_id="+transId;
        System.out.print("Query:"+query);

        Statement st=null;
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;

        }finally{
            if(st!=null)st.close();
        }
    
    
    
    
}// end of updteTransaction method.

 public static int updateCreditCardCategory(int typeId, String cardName, String remarks)throws Exception{
     
      String query="Update Credit_Card_Type Set card_name='"+cardName+"',remarks='"+remarks+"' where type_id="+typeId;
        System.out.print("Query:"+query);

        Statement st=null;
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;

        }finally{
            if(st!=null)st.close();
        }
    
    
     
 }// end of updatecreditType method.
 
public static int updateCreditCardNo(int cardId,  int cardNumber, int pinCode, int amount , String remarks) throws Exception{
    
       String query="Update Credit_Card_No Set card_number='"+cardNumber+"', pin_code='"+pinCode+"', amount='"+amount+"', remarks='"+remarks+"' where card_id="+cardId;
       System.out.print("Query:"+query);

        Statement st=null;
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;

        }finally{
            if(st!=null)st.close();
        }
    
}// end of updateCardNo method.  

  

   
public static Vector getProductName(String code, Vector v)throws Exception{

       String query="Select * from  Product where barcode='"+code+"' ";
       System.out.println("Query:"+query);
       Statement st=null;
       ResultSet result=null;
       try{
           
           st=con.createStatement();
           result=st.executeQuery(query);
           
             //v=new Vector();
            
            while(result.next()){
               
                ProductBean bean=new ProductBean();
               
                bean.setProdCatId(result.getInt("prod_cat_id"));
                bean.setProdId(result.getInt("prod_id"));
                bean.setPrice(result.getInt("price"));
                bean.setProdName(result.getString("prod_name"));
                bean.setRemarks(result.getString("remarks"));
                
              v.addElement(bean);
                
            }// end of while loop.
            
          return v;
           
       }finally{
           if(result!=null)result.close();
           if(st!=null)st.close();
       }
           
}// end of getProduct method.

   
public static CustomerBean getCustomerbyID(int id){
        
       CustomerBean bean=new CustomerBean();
        try {
            
            Statement stm = con.createStatement();
            ResultSet result = stm.executeQuery("select * from Customer where customer_id="+id+"");
            if(result.next()){
                       
            System.out.println("Bean ");
                        bean.setCustomerId(result.getInt("customer_id"));
                        bean.setZipCode(result.getInt("zip_code"));
                        bean.setCustomerName(result.getString("customer_name"));
                        bean.setAddress(result.getString("address"));
                        bean.setContactNumber(result.getString("contact_number"));
                        bean.setCity(result.getString("city"));
                        bean.setEmail(result.getString("email"));
                        bean.setCountry(result.getString("country"));
                        bean.setRemarks(result.getString("remarks"));
            }
            
        } catch (Exception ex) {
           ex.printStackTrace();
        }
        return bean;
}


  public static UserBean checkLogin(String username, String password) {

    UserBean  userBean =new UserBean() ;  
    Statement ps = null;
    ResultSet result = null;

    try {
       

        if (result.next()) {
           userBean.setUserId(result.getInt("user_id"));
           userBean.setUserName(result.getString("user_name"));
           userBean.setUserPassword(result.getString("user_password"));
           
            
        }

    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        try {
            if (result != null) result.close();
            if (ps != null) ps.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    return userBean; // if null => invalid login
}



}// end of databaseManager class.