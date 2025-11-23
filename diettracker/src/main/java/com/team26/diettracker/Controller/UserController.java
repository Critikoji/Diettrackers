// register & login

package com.team26.diettracker.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.team26.diettracker.Dto.RegisterRequest;
import com.team26.diettracker.Model.UserModel;
import com.team26.diettracker.Repositories.UserRepository;
import com.team26.diettracker.Utility.ApiResponse;

@RestController
@RequestMapping("/api/user")
public class UserController{

    private final UserRepository userRepository;

    @Autowired
    public UserController(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    // register user

    @PostMapping("/register")
    public ApiResponse<Void> register(@RequestBody RegisterRequest req){
        try{
            // this checks if the username has been taken
            UserModel existing = userRepository.findByUsername(req.getUsername());
            if(existing != null){
                return new ApiResponse<>(false, "Username already exists");
            }

            boolean success = userRepository.registerUser(req);
            System.out.println("User register success status: " + success);
            return success ? new ApiResponse<>(true, "user registered successfully") : new ApiResponse<>(false, "registration failed");
        } catch (Exception e){
            System.err.println("Exception during user registration: " + e.getMessage());
            e.printStackTrace();
            return new ApiResponse<>(false, "Server error: " + e.getMessage());
        }
    }

    // login
    @PostMapping("/login")
    public ApiResponse<UserModel> login(@RequestBody RegisterRequest req){
        try{
            UserModel user = userRepository.loginUser(req); // I need to add this to UserRepository.java now that I've removed LoginRequest.
            
            if(user == null){ // if the user gets details wrong or doesn't exist
                return new ApiResponse<>(false, "Invalid username or password");
            }
            return new ApiResponse<>(true, "Login successful", user);
        } catch (Exception e){
            return new ApiResponse<>(false, "Server Error: " + e.getMessage());
        }
    }
}
