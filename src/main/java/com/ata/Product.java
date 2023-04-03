package com.ata;

public class Product {
    
    // private members/attributes
    private String name;
    
    private double price;
    
    
    // class constructor for new Product objects, each initialized with names and prices
    public Product(String name, double price) {
    
        
        
        this.name = name;

        this.price = price;
    
    }
    
    
    //* getter methods
    public String getName() {
    
        return name;
    
    }
    
    public double getPrice() {
        
        return price;
    
    }
    
}
