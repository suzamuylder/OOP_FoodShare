/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodshare.requests;

/**
 *
 * stores basic info of a foodShare request
 * parent class for individual and family
 * @author Jisna Jose
 * Student ID: x24229253
 */
public abstract class User {
    //attributes
    protected int userId;
    protected String name;
    protected String contactNumber;
    
    //constructor
    public User(int userId, String name, String contactNumber) {
        this.userId = userId;
        this.name = name;
        this.contactNumber = contactNumber;
    }
    
    //empty constructor
    public User(){
        this(0,"", "");
    }
    
    //getter
    public int getUserId() {
        return userId;
    }
    
    public String getName() {
        return name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    //setter
    public void setUserId(int userId) {    
        this.userId = userId;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public void setContactNumber(String contactNumber) {    
        this.contactNumber = contactNumber;
    }
    
    //abstract method
    public abstract int getParcelSize();
    public abstract String getUserType();

    //text on screen
    @Override
    public String toString() {
        return userId + " - " + name;
    }
}
