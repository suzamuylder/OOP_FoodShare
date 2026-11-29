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
//Parent class
//Stores information shared by all Food Bank locations
public class Location  {
    
    //Encapsulation - location data is kept private
    private String locationId;
    private String name;
    private String address;
    private String openingHours;
    private String area;

    //default constructor
    public Location() {
    }

    //Parameterized constructor used to create a Location object
    public Location(String locationId, String name, String address, String openingHours, String area) {
        this.locationId = locationId;
        this.name = name;
        this.address = address;
        this.openingHours = openingHours;
        this.area = area;
    }

    //Gtters and setter
    public String getLocationId() {
        return locationId;
    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getOpeningHours() {
        return openingHours;
    }

    public void setOpeningHours(String openingHours) {
        this.openingHours = openingHours;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    // Polymorphism
    // Can be overridden by child classes to display additional information
    @Override
    public String toString() {
        return "Location{" + "locationId=" + locationId + ", name=" + name + ", address=" + address + ", openingHours=" + openingHours + ", area=" + area + '}';
    }
    
    //Display a short location info
    public String displayDDetails(){
       return locationId + " - " + name;
    }
    
    //Update opening hours
    public void updateOpeningHours(String openingHours){
        this.openingHours = openingHours;
    }
    
    
}
