package com.team26.diettracker.Repositories;

import org.springframework.data.jpa.repository.JpaRepository; 
import org.springframework.stereotype.Repository;

import com.team26.diettracker.Model.GoalModel;


@Repository
public interface GoalRepository extends JpaRepository<GoalModel, Integer> {  
        // add any quieries here :/

}
