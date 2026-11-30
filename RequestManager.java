/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodshare.requests;

import java.util.ArrayList;
import java.io.File;
import java.util.Scanner;
import java.io.PrintWriter;

/**
 *
 * @author Jisna Jose Student ID: x24229253 Manages parcel requests using
 * ArrayLists
 */
public class RequestManager {

    //ArrayList 
    private ArrayList<User> users;
    private ArrayList<ParcelRequest> requests;

    //files used to have data
    private String usersFile = "users.txt";
    private String requestsFile = "requests.txt";

    //constructor
    public RequestManager() {
        users = new ArrayList<>();
        requests = new ArrayList<>();
        loadFromFile(); //bring the saved data
    }

    //add user and save
    public void addUser(User user) {
        users.add(user);
        saveToFile();
    }

    //display for user by name
    public ArrayList<User> getUsers() {
        return users;
    }

    //search user by name
    public User searchUserByName(String name) {
        for (User user : users) {
            if (user.getName().equalsIgnoreCase(name)) {
                return user;
            }
        }
        return null;
    }

    //add parcel request 
    public void addRequest(ParcelRequest request) {
        requests.add(request);
        saveToFile();
    }

    //return all parcel requests
    public ArrayList<ParcelRequest> getRequests() {
        return requests;
    }

    //search request by requestId
    public ParcelRequest searchRequest(int requestId) {
        for (ParcelRequest request : requests) {
            if (request.getRequestId() == requestId) {
                return request;
            }
        }
        return null;
    }

    //delete a request by ID
    public boolean deleteRequest(int requestId) {
        for (int i = 0; i < requests.size(); i++) {
            if (requests.get(i).getRequestId() == requestId) {
                requests.remove(i);//remove it,
                saveToFile();//save,and 
                return true;//return
            }
        }
        return false;
    }

    //update status
    public boolean updateStatus(int requestId, String newStatus) {
        ParcelRequest request = searchRequest(requestId);
        if (request == null) {
            return false;
        }
        request.setStatus(newStatus);
        saveToFile();
        return true;
    }

    //file
    public void saveToFile(){
        //save users: type 
         try (PrintWriter writer = new PrintWriter(usersFile)) {
            for (User user : users) {
                int familySize = 1;
                if(user instanceof Family) {   //only families have a family size
                    familySize = ((Family) user).getFamilySize();
                }
                writer.println(user.getUserType() + ";" + user.getUserId() + ";"
                        + user.getName() + ";" + user.getContactNumber() + ";" + familySize);
            }
        } catch (Exception e) {
            System.out.println("Error saving users: " + e.getMessage());
        }

        //save requests: id;userName;collectionPoint;dietary;allergies;status
        try (PrintWriter writer = new PrintWriter(requestsFile)) {
            for (ParcelRequest request : requests) {
                writer.println(request.getRequestId() + ";" + request.getUserName() + ";"
                        + request.getCollectionPoint() + ";" + request.getDietaryRequirements() + ";"
                        + request.getAllergies() + ";" + request.getStatus());
            }
        } catch (Exception e) {
            System.out.println("Error saving requests: " + e.getMessage());
        }

    }

    public void loadFromFile(){
        users.clear();
        requests.clear();

        //load users
        try {
            File file = new File(usersFile);
            if (file.exists()) {   //first time there is no file yet
                Scanner scanner = new Scanner(file);
                while (scanner.hasNextLine()) {
                    String[] data = scanner.nextLine().split(";");   //split the line into its values
                    if (data[0].equals("Family")) {
                        users.add(new Family(Integer.parseInt(data[1]), data[2], data[3], Integer.parseInt(data[4])));
                    } else {
                        users.add(new Individual(Integer.parseInt(data[1]), data[2], data[3]));
                    }
                }
                scanner.close();
            }
        } catch (Exception e) {
            System.out.println("Error loading users: " + e.getMessage());
        }

        //load requests
        try {
            File file = new File(requestsFile);
            if (file.exists()) {
                Scanner scanner = new Scanner(file);
                while (scanner.hasNextLine()) {
                    String[] data = scanner.nextLine().split(";");
                    requests.add(new ParcelRequest(Integer.parseInt(data[0]), data[1], data[2], data[3], data[4], data[5]));
                }
                scanner.close();
            }
        } catch (Exception e) {
            System.out.println("Error loading requests: " + e.getMessage());
        }
    }

}
