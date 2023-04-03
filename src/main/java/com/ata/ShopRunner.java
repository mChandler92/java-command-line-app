package com.ata;

import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Scanner;
import javax.annotation.Nullable;

/**
 * The ShopRunner class is the main entry point for the application.
 * It encapsulates a Menu, providing it with a Scanner configured
 * with System.in to allow the menu to read from standard in.
 * When the application starts, the menu's greet and show methods are called.
 */
public class ShopRunner {
    /**
     * Main entry point to the application.
     * Asks the menu's greeting to be printed to standard out by calling its greet method.
     * Asks the menu to be shown by calling its show method.
     * @param args Command line arguments to the application
     */
    public static void main(@Nullable String[] args) {
       
        Product[] products = {new Product("Crew Neck", 20.00), 
                              new Product("V-Neck", 20.00), 
                              new Product("Polo", 25.50), 
                              new Product("Boat Neck", 30.25), 
                              new Product("Tank Top", 15.75)};
        
        Shop shop = new Shop(products);
        
        Menu menu = new Menu(new Scanner(new InputStreamReader(System.in, Charset.forName("UTF-8"))), shop);
        //* object instantiation
        //* unsure of correct argument to pass through
      
        
   

        
                                          
                                         
        

        menu.greet();
        menu.executeMenu();
    }
}
