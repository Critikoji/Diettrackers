package com.team26.diettracker.Repositories;

import org.springframework.data.jpa.repository.JpaRepository; // i need to fix this... trying to get springframework to work is quite challenging

import com.team26.diettracker.Model.UserModel;

import java.util.Optional;

public interface UserRespository extends JpaRepository<UserModel, Long>{
    Optional<UserModel> findByEmail(String email); // again just awaiting UserModel to be done and we can make adjustments as necessary :) 
}


// will be fixed, I'm aware of the errors! :)