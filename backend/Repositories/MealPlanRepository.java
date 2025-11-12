package backend.Repositories;

import backend.Model.MealPlanModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MealPlanRepository extends JpaRepository<MealPlanModel, Integer> {
    // add any quieries here :/
}
