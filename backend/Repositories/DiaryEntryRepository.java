package backend.Repositories;

import backend.Model.DiaryEntryModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DiaryEntryRepository extends JpaRepository<DiaryEntryModel, Integer> {
    // add any quieries here :/
}
