package com.placement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "placements")
public class Placement {

    @Id
    @Column(name = "placement_id") private String placementId;
    @Column(name = "student_id") private String studentId;
    @Column(name = "company_id") private String companyId;
    @Column(name = "role") private String role;
    @Column(name = "package_amount") private double packageAmount;
    @Column(name = "joining_date") private String joiningDate;
    @Column(name = "location") private String location;
    @Column(name = "placement_date") private String placementDate;
    @Column(name = "status") private String status;
    @Column(name = "offer_letter_path") private String offerLetterPath;
    @Column(name = "bond_years") private int bondYears;
    @Column(name = "placement_type") private String placementType;

    public Placement() {}

    public Placement(String placementId, String studentId, String companyId, String role,
                     double packageAmount, String joiningDate, String location,
                     String placementDate, String status, String offerLetterPath,
                     int bondYears, String placementType) {
        this.placementId = placementId; this.studentId = studentId; this.companyId = companyId;
        this.role = role; this.packageAmount = packageAmount; this.joiningDate = joiningDate;
        this.location = location; this.placementDate = placementDate; this.status = status;
        this.offerLetterPath = offerLetterPath; this.bondYears = bondYears; this.placementType = placementType;
    }

    public String getPlacementId() { return placementId; }
    public void setPlacementId(String placementId) { this.placementId = placementId; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getCompanyId() { return companyId; }
    public void setCompanyId(String companyId) { this.companyId = companyId; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public double getPackageAmount() { return packageAmount; }
    public void setPackageAmount(double packageAmount) { this.packageAmount = packageAmount; }
    public String getJoiningDate() { return joiningDate; }
    public void setJoiningDate(String joiningDate) { this.joiningDate = joiningDate; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getPlacementDate() { return placementDate; }
    public void setPlacementDate(String placementDate) { this.placementDate = placementDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getOfferLetterPath() { return offerLetterPath; }
    public void setOfferLetterPath(String offerLetterPath) { this.offerLetterPath = offerLetterPath; }
    public int getBondYears() { return bondYears; }
    public void setBondYears(int bondYears) { this.bondYears = bondYears; }
    public String getPlacementType() { return placementType; }
    public void setPlacementType(String placementType) { this.placementType = placementType; }
}
