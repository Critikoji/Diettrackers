package com.team26.diettracker.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.team26.diettracker.Model.DiaryEntryModel;

@Repository
public interface DiaryEntryRepository extends JpaRepository<DiaryEntryModel, Integer> {
    // add any quieries here :/
}
