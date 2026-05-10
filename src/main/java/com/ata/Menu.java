package com.ata;

import java.util.Scanner;

/**
 * Menu class is responsible for greeting the user, showing a menu
 * to the user for interaction with the application.
 * The class maintains a String[] array of menu options, which it
 * uses for printing the menu to standard out.
 * The class is also responsible for responding to user interaction
 * with respect to its menu.
 */
public class Menu {
    private Shop shop;
    
    //private String[] menuOptions = {"Exit", "List Products", "Buy Product", "Find Product", "Show Cart", "Checkout"};
    
    private Scanner scanner;
    
    //private int optionId;
    
    private MenuOption option;

    /**
     * Class constructor, which expects a Scanner object
     * It allows for the user to specify how a Scanner is to
     * be configured outside this class and for basic inversion of control.
     * @param scanner takes in a Scanner object to initialize
     * @param shop takes in a shop object to initialize
     */
    public Menu(Scanner scanner, Shop shop) {
        this.scanner = scanner;
        this.shop = shop;  
    }

    /**
     * Prints the menu to standard output, using the class's menuOptions array.
     * It accepts user input using the encapsulated Scanner instance.
     * All output is printed to standard out.
     * All input is collected from standard in.
     */
    public void executeMenu() {
        printMenu();
        getNextOptionFromUser();
    }
          





    

    // ******** MISSING GET METHOD FOR OPTION/OPTIONID??? ************
    
    private MenuOption getNextOptionFromUser() {       
        
       int optionId = getNextIntFromUser(); 
       System.out.println("");
        
       MenuOption option = MenuOption.fromOptionId(optionId);
       
       handleShopperMenuOptionSelection(option);
        
        return option;
    }
        
   
    
    private void handleShopperMenuOptionSelection(MenuOption option) {
        
        System.out.println("");
        System.out.println(option + " passed in to handle method");
        System.out.println("");

        this.option = option;

        
        
        do {
            
            
                   
            switch(option) {    
                
                case EXIT: 
                    //System.out.println("asdfadf");
                    break;
                case LIST_PRODUCTS: 
                    shop.printProducts();
                    break;
                case BUY_PRODUCT: System.out.println("Please enter the ID of the product you would like to purchase:");
                    int id = getNextIntFromUser();
                    System.out.println("");
                    shop.getProduct(id);
                    break;
                case FIND_PRODUCT:
                    System.out.println("Enter the item to search for:");
                    //changed itemToFind to searchText for consistency
                    String searchText = getNextStringLineFromUser();
                    System.out.println("");
                    shop.findProduct(searchText); 
                    break;
                case SHOW_CART:
                    shop.showDetails();
                    break;
                case CHECKOUT:
                    shop.checkout();
                    break;
            }
            
            if (option != MenuOption.EXIT) {
                printMenu();
                option = getNextOptionFromUser();
            }
            
        } while (option != MenuOption.EXIT);
        
        exit();
    } 


   
    
        /*
        
        
        int menuOption = 0;
        do {
            
            printMenu();          
            menuOption = scanner.nextInt();
        
            if (menuOption == 1) {
                shop.printProducts();
                
            } else if (menuOption == 2) {
                System.out.println("Please enter the ID of the product you would like to purchase:");
                int id = getNextIntFromUser();
                shop.getProduct(id);
                       
            } else if (menuOption == 3) {
                System.out.println("Enter the item to search for:");
                //changed itemToFind to searchText for consistency
                String searchText = getNextStringLineFromUser();
                shop.findProduct(searchText);
            
            } else if (menuOption == 4) {
                // call to cart method, nested within shop method bc encapsulation     
                shop.showDetails();
                
            } else if (menuOption == 5) {
                // call to cart method, nested within shop method
                shop.checkout();
            } 
            
           
                   
        } while (menuOption > 0);
        
        exit();
    }

    */
    

    /**
     * Asks the user to enter their name.
     * After the user provides their name, it outputs a greeting to the user to standard out.
     */
    public void greet() {
    
        System.out.println("");
        System.out.println("PROGRAM START...");
        System.out.println("Hello. Please enter your name:");
                           
        String name = scanner.nextLine();
        System.out.println("");

        System.out.println("Welcome, " + name + " to " + shop.getName() + "!");
        
    }
    

    /**
     * Prints the menu header and menu options.
     */
    private void printMenu() {
        System.out.println();
        System.out.println("==================== Main Menu ====================");
        System.out.println("Select an option using one of the numbers shown:");
        System.out.println();

        /*for (int i = 0; i < menuOptions.length; i++) {
            System.out.print(i + ": ");
            System.out.println(menuOptions[i]);
        }*/
        
        // cycle through enumerations instead of array of menu strings
        for (MenuOption option : MenuOption.values()) {
            System.out.println(option.getId() + ": " + option.getDisplayValue());
        }

        System.out.println(); 
        System.out.println("====================================================");
        System.out.println("...");
}
                          
    /**
     * Prints an exit statement and closes the scanner object.
     */
    private void exit() {
        System.out.println("Exiting now. Goodbye.");
        scanner.close();
    }

    /**
     * Collects next user-entered int.
     * @return integer value denoting the user selection
     */
    private int getNextIntFromUser() {
        return scanner.nextInt();
    }

    /**
     * Skips a line of empty input from the scanner's input stream
     * and then returns the next available line.
     * @return string representing the line of input typed by the user
     */
    private String getNextStringLineFromUser() {
        scanner.nextLine();
        return scanner.nextLine();
    }
}
