/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodshare.requests;

/**
 *
 * @author jisna Jose
 * x24229253
 */
public class ParcelRequest implements Trackable{
    //attributes
    private int requestId;
    private String userName;
    private String collectionPoint;
    private String dietaryRequirements;
    private String allergies;
    private String status;
    
    //constructor
    public ParcelRequest(int requestId, String userName, 
            String collectionPoint,String dietaryRequirements,
            String allergies, String status){
        this.requestId = requestId;
        this.userName = userName;
        this.collectionPoint = collectionPoint;
        this.dietaryRequirements = dietaryRequirements;
        this.allergies = allergies;
        this.status = status;
    }
    
    //empty constructor
    public ParcelRequest(){
        this(0, "", "", "", "", "Pending");
    }
    
    //setter
    @Override
    public void setStatus(String status) {
        this.status = status;
    }

    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setCollectionPoint(String collectionPoint) {
        this.collectionPoint = collectionPoint;
    }

    public void setDietaryRequirements(String dietaryRequirements) {
        this.dietaryRequirements = dietaryRequirements;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }
    

    //getter
    public int getRequestId() {
        return requestId;
    }

    public String getUserName() {
        return userName;
    }

    public String getCollectionPoint() {
        return collectionPoint;
    }

    @Override
    public String getStatus() {
        return status;
    }
    
        public String getDietaryRequirements() {
        return dietaryRequirements;
    }

    public String getAllergies() {
        return allergies;
    }

   
    //text shown on screen 
    @Override
    public String toString(){
        return "Request " + requestId + " - " + userName + " - " + collectionPoint + " - " + status;
    }   
}
