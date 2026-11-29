/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodshare.FoodBank;

/**
 *
 * @author Nadia Rahman
 * StudentID: x25416202
 */
public class FoodBank extends Location{
    
    private int stockLevel;
    private String managerName;

    //default constructor
    public FoodBank() {
    }

    //Parameterized constructor
    public FoodBank(int stockLevel, String managerName, String locationId, String name, String address, String openingHours, String area) {
        super(locationId, name, address, openingHours, area);
        this.stockLevel = stockLevel;
        this.managerName = managerName;
    }

    //setters and getters
    public int getStockLevel() {
        return stockLevel;
    }

    public void setStockLevel(int StockLevel) {
        this.stockLevel = StockLevel;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }
    
    //add stock
    public void addStock( int amount){
       stockLevel += amount;
    }
    
    //remove stock
    public void removeStock(int amount){
        if(stockLevel >= amount) {
            stockLevel -= amount;
        }
    }
    
    //check stock level
    public String checkStockLevel(){
        return "Stock Level: " + stockLevel;
    }
    
    //check if stock is low
    public boolean lowStockAlert() {
        return stockLevel < 20;
    }

    //display Food Bank details
    @Override
    public String toString() {
        return super.toString() + "stockLevel=" + stockLevel + ", managerName=" + managerName;
    }
    
    
}
