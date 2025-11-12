package backend.Repositories;

import backend.Model.MealItemModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MealItemRepository extends JpaRepository<MealItemModel, Integer> {
    // add any quieries here :/
}
