package com.placement.repository;
import com.placement.model.Interview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface InterviewRepository extends JpaRepository<Interview, String> {
    List<Interview> findByStudentId(String studentId);
    List<Interview> findByCompanyId(String companyId);
    List<Interview> findByApplicationId(String applicationId);
}
