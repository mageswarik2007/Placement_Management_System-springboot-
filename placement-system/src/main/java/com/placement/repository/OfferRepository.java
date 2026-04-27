package com.placement.repository;
import com.placement.model.Offer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface OfferRepository extends JpaRepository<Offer, String> {
    List<Offer> findByStudentId(String studentId);
    List<Offer> findByCompanyId(String companyId);
    List<Offer> findByOfferStatus(String status);
}
