// handles the methods and such for the user (e.g., update profile, register, delete profile)
package com.team26.diettracker.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.team26.diettracker.Dto.RegisterRequest;
import com.team26.diettracker.Model.UserModel;
import com.team26.diettracker.Repositories.UserRespository;
import com.team26.diettracker.Utility.ApiResponse;

import java.util.Optional;

@RestController
@RequestMapping("api/users")
public class UserController{
    @Autowired
    private UserRespository userRepository;
    
    /* 
    @PostMapping("/register")
    public ApiResponse<UserModel> registerUser(@RequestBody RegisterRequest request){
        if (userRepository.findByEmail(request.getEmail()).isPresent()){
            return new ApiResponse<>(false, "Email already exists");
        }
    }
    
    */
    
}