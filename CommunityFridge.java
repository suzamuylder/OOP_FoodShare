/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodshare.FoodBank;

import foodshare.FoodShareTheme;

/**
 *
 * @author Nadia Rahman
 * StudentID: x25416202
 */
public class CommunityFridge extends Location {
    
    private int currentStock;
    private int maxCapacity;

    //default constructor
    public CommunityFridge() {
    }

    //Parameterized constructor
    public CommunityFridge(int currentStock, int maxCapacity, String locationId, String name, String address, String openingHours, String area) {
        super(locationId, name, address, openingHours, area);
        this.currentStock = currentStock;
        this.maxCapacity = maxCapacity;
    }

    //setetrs and getters
    public int getCurrentStock() {
        return currentStock;
    }

    public void setCurrentStock(int currentStock) {
        this.currentStock = currentStock;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }
    
    //add items
    public void addItems(int amount){
        currentStock += amount;
    }
    
    //remove items
    public void removeItems(int amount){
        if (currentStock >= amount){
            currentStock -= amount;
        }
    }
    
    //check fridge capacity
    public String checkCapacity() {
        return "Current Stock: " + currentStock + "/ Max Capacity: " +maxCapacity;
    }
    
    //check if stock is low
    public boolean lowStockAlert(){
        return currentStock < 20;
       
    }

    //display community fridge details
    @Override
    public String toString() {
        return super.toString() + "currentStock=" + currentStock + ", maxCapacity=" + maxCapacity;
    }
    
    
}
