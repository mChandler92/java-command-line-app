package com.ata;
import java.util.ArrayList;

public class Shop {
    private String shopName;
    // Product string array --> array of Product objects --> arrayList
    private ArrayList<Product> products;
    private Cart cart;
   
   
    // default constructor removed
    
    //parametized constructor
    public Shop(String shopName, ArrayList<Product> products) {
        this.shopName = shopName;
        this.products = products;
        
        cart = new Cart();
        
     
        
    }
         
    
    public void printProducts() {
        System.out.println("-------------------- Products --------------------");
        System.out.println("");
            
        /* for (int i = 0; i < products.length; i++) {
            // NEED TO FIGURE OUT HOW TO PRINT WITH NEW GETTER METHODS!!!
            System.out.println("ID " + i + ": " + products[i].getName() + " - $" + products[i].getPrice());
            
        }  */  
        
        for (Product p : products) {
            
            System.out.println("ID " + p.getID() + ": " + p.getName() + " - $" + p.getPrice());    
        }
        //System.out.println("---------------------------------------------------");
    }
    
    
    // trial method for taking user input for ID to be passed to addItem cart method
    public void getProduct(int id) {
        // if entered int ID is valid via new shop method findId, proceed to cart.addItem within shop class
        // check to see if inputed ID exists within the product database
        //(searchID <= products.length) {
        if (id <= products.size() && id >= 0) {
            cart.addItem(products.get(id));             
        } else {
                        
            System.out.println("That item ID is invalid and could not be added to the cart.");
            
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
     

    public void showDetails() {
        cart.showDetails();
    }
    
    public void checkout() {
        if (cart.checkout()) {
            System.out.println("Thank you for shopping at " + shopName + ".");
        
        }
        
        //cart.checkout();
        //System.out.println("Thank you for shopping at " + this.shopName + ".");
        
    }



}

