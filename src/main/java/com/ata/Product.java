package com.ata;

public class Product {
    
    // private members/attributes 
    private int id;
    
    private String name;
    
    private double price;
    
    
    // class constructor for new Product objects, each initialized with names and prices
    public Product(int id, String name, double price) {
      
        this.name = name;

        this.price = price;
        
        this.id = id;
    
    }
    
    
    // these getter methods reference the class private members
    public int getID() {
        
        return id; 
        
    }
    
    public String getName() {
    
        return name;
    
    }
    
    public double getPrice() {
        
        return price;
    
    }
    
}
