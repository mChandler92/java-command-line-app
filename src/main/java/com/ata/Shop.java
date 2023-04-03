package com.ata;
import java.util.ArrayList;

public class Shop {
    
    private String shopName;
    
    // Product string array --> array of Product objects --> arrayList
    private ArrayList<Product> products;
   
   
    // default constructor removed
    
    //parametized constructor
    public Shop(String shopName, ArrayList<Product> products) {

        //may not need cloning method now
        this.shopName = shopName;
        
        this.products = products;
        
    }
         
    
    public void printProducts() {
       
        System.out.println("--Products--");
       
            
        /* for (int i = 0; i < products.length; i++) {
            // NEED TO FIGURE OUT HOW TO PRINT WITH NEW GETTER METHODS!!!
            System.out.println("ID " + i + ": " + products[i].getName() + " - $" + products[i].getPrice());
            
        }  */  
        
        for (Product p : products) {
            
            System.out.println("ID " + p.getID() + ": " + p.getName() + " - $" + p.getPrice());    
            
          
        }
        
        
        
        
        
    }
    
    public int findProduct(String searchText) {
   
        for (Product p : products) {
            
            if (searchText.equals(p.getName())) {
                 
                System.out.println(p.getName() + " was found and its product id is " + p.getID());
                
                return p.getID();
                
            }  
            
        }
       
        System.out.println("That product was not found.");  
        
        return -1; 
           
    }
    
    
    
    public String getName() {
        
        return shopName;   
        
    }
     
}

