package com.placement.repository;
import com.placement.model.Placement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface PlacementRepository extends JpaRepository<Placement, String> {
    List<Placement> findByStudentId(String studentId);
    List<Placement> findByCompanyId(String companyId);
    List<Placement> findByStatus(String status);
}
