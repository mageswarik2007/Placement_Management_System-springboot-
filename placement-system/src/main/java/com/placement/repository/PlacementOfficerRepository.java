package com.placement.repository;
import com.placement.model.PlacementOfficer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface PlacementOfficerRepository extends JpaRepository<PlacementOfficer, String> {
    List<PlacementOfficer> findByDesignation(String designation);
}
