package com.placement.repository;
import com.placement.model.Training;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface TrainingRepository extends JpaRepository<Training, String> {
    List<Training> findByTrainingType(String trainingType);
}
