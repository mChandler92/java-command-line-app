package com.ata;
import java.math.BigDecimal;
import java.util.ArrayList;

public class Cart {
   
    // new object array of items in the cart. initialized as empty
    private ArrayList<Product> items = new ArrayList<>();
    private BigDecimal total = new BigDecimal(0);
    private double taxRate = 10.00;
   
    /* parametized constructor for Cart. New objects created in ShopRunner
    public Cart (ArrayList<Product> items, double total, double taxRate) {
      
        this.items = items;
        this.total = total;
        this.taxRate = taxRate;
         } 
    */
    
    
    
    
    public void addItem(Product p) {
        
        // functionality for adding p array value to cart array of items
        items.add(p);
        
        // functionlity for a running total for price of items added to cart
        total = total.add(BigDecimal.valueOf(p.getPrice()));
        System.out.println(p.getName() + " has been added to your cart.");
        
    }
    

    public void showDetails() {
        
        //BigDecimal newTotal = new BigDecimal(taxRate).multiply(total);
        
        if (!this.checkIsEmpty()) {
    
            System.out.println("--Cart--");
            System.out.println("Item Count: " + items.size());
            System.out.println("Items:");
                
            // loops throught array to print all cart items with price on each line.          
            for (Product p : items) {
            
                //String priceOutput = String.format("$%.2f", p);
                //System.out.print(p.getName() + ": " + p.getPrice());
                System.out.println(p.getName() + ": $" + p.getPrice());
            
            }
       
            // will require heavy string/int formatting!                   
            System.out.println("");  
        
            String preTaxTotal = String.format("Subtotal: $%.2f", total);
            System.out.println(preTaxTotal);
            
            String showTax = String.format("Tax:       %.2f%%", taxRate);
            System.out.println(showTax);

            String postTaxTotal = String.format("Total:    $%.2f", total.add(total.multiply(BigDecimal.valueOf(taxRate / 100))));
            System.out.println(postTaxTotal);                         
                           
        } else { 
            System.out.println("The cart is empty. Please add at least one product to see it in the cart.");
        }
    }
    
    
    
    public Boolean checkout() {
    
        if (this.checkIsEmpty()) {
            
            System.out.println("Your cart is currently empty. Please add at least one product to check out.");
            
            return false;
            
        } else {
            String checkoutTotal = String.format("Your total is $%.2f", 
                total.add(total.multiply(BigDecimal.valueOf(taxRate / 100))));
            System.out.println(checkoutTotal);
            this.items.clear();
            //System.out.println(items);
            return true;
            
        }        
    }
    
    
    public Boolean checkIsEmpty() {
        return items.size() == 0;    
    }
}
