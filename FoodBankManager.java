/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodshare.FoodBank;

/**
 *
 * @author Nadia Rahamn
 * Student ID: x25416202
 */
public class FoodBankManager {

    public FoodBankManager() {/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodshare.FoodBank;

import java.util.ArrayList;
import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 *
 * @author Nadia Rahamn
 * Student ID: x25416202
 */
public class FoodBankManager {

    // ArrayList stores all FoodBank and CommunityFridge objects
    private ArrayList<Location> locations;

    // File used to save and load location data
    private String fileName = "locations.txt";

    // Constructor
    //create the ArrayList and loads saved data from file
    public FoodBankManager() {
        locations = new ArrayList<>();
        loadFromFile();
    }

    //Add a new location and save it to file
    public void addLocation(Location location) {
    locations.add(location);
    saveToFile();
}

    // return all locations
    public ArrayList<Location> getLocations() {
        return locations;
    }

    // Search for a location using its ID
    public Location searchLocation(String locationId) {
        for (Location location : locations) {

            if (location.getLocationId().equalsIgnoreCase(locationId)) {
                return location;
            }
        }
        return null;
    }

    // Delete a location using its ID
    public boolean deleteLocation(String locationId) {
        for (int i = 0; i < locations.size(); i++) {
            if (locations.get(i).getLocationId()
                .equalsIgnoreCase(locationId)) {

            locations.remove(i);
            saveToFile();
            return true;
            }
        }
        return false;
    }

    // Display all locations as a String
    public String displayLocations() {
        String output = "";
        for (Location location : locations) {
            output += location.toString() + "\n";
        }
        return output;
    }

    // return the total number of locations
    public int getTotalLocations() {
        return locations.size();
    }

    // Check if the ArrayList is empty
    public boolean isEmpty() {
        return locations.isEmpty();
    }

    // File Writing - save all locations so data is kept after closing the application
    public void saveToFile() {

        try (PrintWriter writer = new PrintWriter(fileName)) {
            for (Location location : locations) {
                //Polymorphism - save different child objects using the same Location reference
                if (location instanceof FoodBank) { 
                    FoodBank bank = (FoodBank) location;
                    writer.println(
                        "FoodBank," +
                        bank.getLocationId() + "," +
                        bank.getName() + "," +
                        bank.getAddress() + "," +
                        bank.getOpeningHours() + "," +
                        bank.getArea() + "," +
                        bank.getStockLevel() + "," +
                        bank.getManagerName()
                    );
                //save community Fridge data
                } else if (location instanceof CommunityFridge) { 
                    CommunityFridge fridge = (CommunityFridge) location;
                    writer.println(
                        "CommunityFridge," +
                        fridge.getLocationId() + "," +
                        fridge.getName() + "," +
                        fridge.getAddress() + "," +
                        fridge.getOpeningHours() + "," +
                        fridge.getArea() + "," +
                        fridge.getCurrentStock() + "," +
                        fridge.getMaxCapacity()
                    );
                }
            }
        } catch (Exception e) { // handle file writing error
            e.printStackTrace();
        }
    }

    // File Reading - load saved locations when the application starts
    public void loadFromFile() {
        locations.clear(); //remove existing data before loading

        try {
            File file = new File(fileName);
            if (!file.exists()) { //check if the file exists
                return;
            }
                
            Scanner scanner = new Scanner(file);
            // Read each line from the file and recreate the saved objects
            while (scanner.hasNextLine()) {
                // split the line into separate values
                String line = scanner.nextLine();
                String[] data = line.split(",");
                // make sure the file data is valid
                if (data.length >=8){
                    // Polymorphism - create the correct object type when loading data
                    if (data[0].equals("FoodBank")) {
                        FoodBank bank = new FoodBank(
                            Integer.parseInt(data[6]),
                            data[7],
                            data[1],
                            data[2],
                            data[3],
                            data[4],
                            data[5]
                    );
                    locations.add(bank);
                    
            // Create a CommunityFridge object from file data
            } else if (data[0].equals("CommunityFridge")) {
                CommunityFridge fridge = new CommunityFridge(
                    Integer.parseInt(data[6]),
                    Integer.parseInt(data[7]),
                    data[1],
                    data[2],
                    data[3],
                    data[4],
                    data[5]
                );
                //Add CommunityFridge object to ArrayList
                locations.add(fridge);
            }
        }
    }

            scanner.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
    }
    
    
    
    
}
