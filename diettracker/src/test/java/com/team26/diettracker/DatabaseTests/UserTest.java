package com.team26.diettracker.DatabaseTests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.team26.diettracker.Dto.RegisterRequest;
import com.team26.diettracker.Model.UserModel;
import com.team26.diettracker.Repositories.UserRepository;

//if you've just registered then you can use this file to see if your entry has been included in the database
public class UserTest {

    private UserRepository userRepository;

    @BeforeEach
    public void setup() {
        userRepository = new UserRepository();
    }

    @Test  //run this to show the existing tables of users. 
    public void ShowUsers(){
        ShowTable.printTable("users");
    }

    @Test
    //add login details here 
    public void AddUser() {
        RegisterRequest req = new RegisterRequest();
        req.setFirstName("Kaye"); //edit these values
        req.setSurname("Weest"); //edit these values
        req.setUsername("KanyeWest1"); //edit these values
        req.setPasswordHash("Cousins"); //edit these values
        req.setGender("Male"); //edit these values
        req.setDateOfBirth("1995-09-01"); //edit these values
        req.setHeight(210.0); //edit these values
        req.setWeight(543.0); //edit these values

        boolean registered = userRepository.registerUser(req);
        assertTrue(registered, "User registered!");

        UserModel user = userRepository.findByUsername(req.getUsername());
        assertNotNull(user);
        assertEquals(req.getUsername(), user.getUsername());
        assertEquals(req.getPasswordHash(), user.getPasswordHash());

        ShowTable.printTable("users");
    }

    @Test 
    //test login here. Make sure the exact details match the database entries. if not it will show errors
    public void testLoginUser() {
        RegisterRequest req = new RegisterRequest();
        req.setUsername("Litms"); //edit these values
        req.setPasswordHash("hashedpasswoerd"); //edit these values

        UserModel user = userRepository.loginUser(req);
        assertNotNull(user);
        assertEquals(req.getUsername(), user.getUsername());
    }
    @Test
    public void testLoginWithWrongPassword() {
        RegisterRequest req = new RegisterRequest();
        req.setUsername("KaenyeWest1"); //edit these values
        req.setPasswordHash("wrongpassword"); //edit these values

        UserModel user = userRepository.loginUser(req);
        assertNull(user); //prints nothing if the password is wrong
    }

    @Test
    public void testLoginWithNonExistingUser() {
        RegisterRequest req = new RegisterRequest();
        req.setUsername("nonexistentuser");
        req.setPasswordHash("somepassword");

        UserModel user = userRepository.loginUser(req);
        assertNull(user); //prints nothing if there is no user in database with the provided detials
    }
        
}
