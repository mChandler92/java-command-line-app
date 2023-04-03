package com.ata;

public class Shop {
    
  
    // converted products string array to array of objects, products object is declared
    // how to add parameter for OBJECT array?
    private Product[] products;
   
   
    // default constructor
    //public Shop() {}
    
    //parametized constructor
    public Shop(Product[] products) {

        //may not need cloning method now
        this.products = products.clone();
        
    }
         
    
    public void printProducts() {
       
        System.out.println("--Products--");
       
            
        for (int i = 0; i < products.length; i++) {
            // NEED TO FIGURE OUT HOW TO PRINT WITH NEW GETTER METHODS!!!
            System.out.println("ID " + i + ": " + products[i].getName() + " - $" + products[i].getPrice());
            
        }   
    }
    
    public int findProduct(String searchText) {
   
        for (int i = 0; i < products.length; i++) {
            
            if (searchText.equals(products[i].getName())) {
                 
                System.out.println(products[i].getName() + " was found and its product id is " + i);
                
                return i;
                
            }
        }
        
        System.out.println("That product was not found.");  
        
        return -1;
    
    }
}

