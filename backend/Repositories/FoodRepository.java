package  backend.FoodRepository;

import backend.Model.FoodModel; 
import backend.Model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/* imports will work once the files in Model have been made :) (and when I fix the springboot- go easy on me, it's my first time using it) */

public interface UserRespository extends JpaRepository<FoodModel, Long>{
    List<FoodModel> findByUser(UserModel user); // can change as necessary when FoodModel/UserModel is done! 
}

// will be fixed, I'm aware of the errors! :)
