package  com.team26.diettracker.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.team26.diettracker.Model.FoodModel;

import java.util.List;


@Repository
public interface FoodRepository extends JpaRepository<FoodModel, Long>{
    List<FoodModel> findByUserId(Long userId);
}
