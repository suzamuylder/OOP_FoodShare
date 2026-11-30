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
public class Family extends User{
    
    // Family attribute
    private int familySize;

   
     //Constructor
    public Family(int userId, String name,String contactNumber, int familySize){
        super(userId, name, contactNumber); //user part
        this.familySize = familySize;       //family part
    }
    
    //empty constructor
    public Family(){
        super();
        this.familySize = 2; //a family has atleast 2 
    }

    //setter
    public void setFamilySize(int familySize) {
        this.familySize = familySize;
    }
      
    //getter
    public int getFamilySize(){
        return familySize;
    }
    
    //a family parcel is for everyone
    @Override
    public int getParcelSize(){
        return familySize;
    }
    
    @Override 
    public String getUserType(){
        return "Family";
    }   
    
}
