/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodshare.requests;

/**
 *
 * @author Jisna Jose
 * Student ID: x24229253
 */
public class Individual extends User{
    //constructor
    public Individual(int userId, String name, String contactNumber) {
        super(userId, name, contactNumber);
    }
    
    //empty constructor
    public Individual(){
        super(); //"user" use your empty constructor
    }
    
    //individual gets one parcel
    @Override
    public int getParcelSize(){
        return 1;
    }
    
    //type of user
    @Override
    public String getUserType(){
        return "Individual";
    }
}
