package com.ata;

public class Shop {
    
    private String[] products;
   
    public Shop(String[] products) {

        this.products = products.clone();
        
    }
         
    
    public void printProducts() {
   
        System.out.println("--Products--");
            
        for (int i = 0; i < products.length; i++) {
        
            System.out.println("ID " + i + ": " + products[i]);
            
        }   
    }
    
    public int findProduct(String searchText) {
    
   
        for (int i = 0; i < products.length; i++) {
            
            if (searchText.equals(products[i])) {
                 
                System.out.println(products[i] + " was found and its product id is " + i);
                
                return i;
                
            }
        }
        
        System.out.println("That product was not found.");  
        
        return -1;
    
    }
}
