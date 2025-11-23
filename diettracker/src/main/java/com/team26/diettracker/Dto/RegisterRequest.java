// handles registration requests 

package com.team26.diettracker.Dto;

public class RegisterRequest{
    private String first_name;
    private String surname;
    private String username;
    private String password;
    private String gender;
    private String dateOfBirth; // in format "YYYY-MM-DD"
    private double height; // in centimeters
    private double weight; // in kilograms

    public RegisterRequest(){}

    public String getFirstName(){
        return first_name;
    }
    public void setFirstName(String first_name){
        this.first_name = first_name;
    }

    public String getSurname(){
        return surname;
    }
    public void setSurname(String surname){
        this.surname = surname;
    }
    
    public String getUsername(){
        return username;
    }
    public void setUsername(String username){
        this.username = username;
    }


    public String getPasswordHash(){
        return password;
    }
    public void setPasswordHash(String password){
        this.password = password;
    }


    public String getGender(){
        return gender;
    }
    public void setGender(String gender){
        this.gender = gender;
    }


    public String getDateOfBirth(){
        return dateOfBirth;
    }
    public void setDateOfBirth(String dateOfBirth){
        this.dateOfBirth = dateOfBirth;
    }


    public double getHeight(){
        return height;
    }
    public void setHeight(double height){
        this.height = height;
    }


    public double getWeight(){
        return weight;
    }
    public void setWeight(double weight){
        this.weight = weight; 
    }


    



    //I have added some new attributes for now. I removed email as I don't think we need it right now. will include in a bit - Kelvin
    //you can work and adding more or modifying these attributes as needed


    // added the setters and getters - Olivia
}
