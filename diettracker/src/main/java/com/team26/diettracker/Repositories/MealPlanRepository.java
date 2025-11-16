package com.team26.diettracker.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.team26.diettracker.Model.MealPlanModel;

@Repository
public interface MealPlanRepository extends JpaRepository<MealPlanModel, Integer> {
    // add any quieries here :/
}
