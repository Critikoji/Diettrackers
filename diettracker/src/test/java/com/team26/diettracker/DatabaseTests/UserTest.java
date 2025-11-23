package com.team26.diettracker.DatabaseTests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.team26.diettracker.Repositories.UserRepository;

public class UserTest { 

    private UserRepository userRepository;
    private String lastRegisteredUsername; // Store the username of the last registered user. This fixes the duplucation issue

    @BeforeEach
    public void setup() {
        userRepository = new UserRepository();
    }

    @Test  //run this to show the existing tables of users. 
    public void ShowUsers(){
        ShowTable.printTable("users");
    }
/*Methods to try (All Methods work here)
    @Test
    //add login details here 
    public void AddUser() {
        RegisterRequest req = new RegisterRequest();
        long timestamp = System.currentTimeMillis();
        String uniqueUsername = "KanyeWest" + timestamp;
        req.setFirstName("Kaye");
        req.setSurname("Weest");
        req.setUsername(uniqueUsername);
        req.setPasswordHash("Cousins");
        req.setGender("Male");
        req.setDateOfBirth("1995-09-01");
        req.setHeight(210.0);
        req.setWeight(543.0);

        boolean registered = userRepository.registerUser(req);
        assertTrue(registered, "User registered!");
        lastRegisteredUsername = uniqueUsername;

        UserModel user = userRepository.findByUsername(req.getUsername());
        assertNotNull(user);
        assertEquals(req.getUsername(), user.getUsername());
        assertEquals(req.getPasswordHash(), user.getPasswordHash());

        ShowTable.printTable("users");
    }


    @Test 
    //test login here. Make sure the exact details match the database entries. if not it will show errors
    public void testLoginUser() {
        if (lastRegisteredUsername == null) {
            // Register a new user to ensure user exists
            RegisterRequest registerReq = new RegisterRequest();
            long timestamp = System.currentTimeMillis();
            String uniqueUsername = "SamColton123" + timestamp;
            registerReq.setFirstName("Same");
            registerReq.setSurname("Colon");
            registerReq.setUsername(uniqueUsername);
            registerReq.setPasswordHash("Rebecca123");
            registerReq.setGender("Male");
            registerReq.setDateOfBirth("1965-05-10");
            registerReq.setHeight(180.0);
            registerReq.setWeight(70.0);
            boolean registered = userRepository.registerUser(registerReq);
            assertTrue(registered, "User registered for login test!");
            lastRegisteredUsername = uniqueUsername;
        }

        RegisterRequest req = new RegisterRequest();
        req.setUsername(lastRegisteredUsername);
        req.setPasswordHash("Cousins");

        UserModel user = userRepository.loginUser(req);
        assertNotNull(user);
        assertEquals(req.getUsername(), user.getUsername());
    }
    @Test
    public void testLoginWithWrongPassword() {
        RegisterRequest req = new RegisterRequest();
        req.setUsername("KanyeWest1");
        req.setPasswordHash("wrongpassword");

        UserModel user = userRepository.loginUser(req);
        assertNull(user);
    }

    @Test
    public void testLoginWithNonExistingUser() {
        RegisterRequest req = new RegisterRequest();
        req.setUsername("nonexistentuser");
        req.setPasswordHash("somepassword");

        UserModel user = userRepository.loginUser(req);
        assertNull(user);
    }
         */
}
