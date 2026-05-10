package com.ata;

public enum MenuOption {
    
    EXIT(0, "Exit"),
    LIST_PRODUCTS(1, "List Products"),
    BUY_PRODUCT(2, "Buy Product"),
    FIND_PRODUCT(3, "Find Product"),
    SHOW_CART(4, "Show Cart"),
    CHECKOUT(5, "Checkout");
   
  
    private int id;
    private String displayValue;
    
    // set optionId to id for other class to obtain enum prop
    public int getId() {
        return id;
    }

    public String getDisplayValue() {
        return displayValue;
    }

    
    
    // @param optionId input from user to verify enum option. Will pass back valid option value
    public static MenuOption fromOptionId(int optionId) {
    
        for (MenuOption option : MenuOption.values()) {
            if (option.id == optionId) {
              //System.out.println(option);

                return option;
                
            }
        }
        
        throw new IllegalArgumentException(String.format("Menu option ID %d is not an available option.", optionId));
    }

    
 
    // constructor to set each enum member values
    MenuOption(int id, String displayValue) {
        this.id = id;
        this.displayValue = displayValue;
    }   
}
