package com.team26.diettracker.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.team26.diettracker.Model.MealItemModel;

@Repository
public interface MealItemRepository extends JpaRepository<MealItemModel, Integer> {
    // add any quieries here :/
}
