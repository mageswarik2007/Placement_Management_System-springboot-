package com.placement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "offers")
public class Offer {

    @Id
    @Column(name = "offer_id") private String offerId;
    @Column(name = "student_id") private String studentId;
    @Column(name = "company_id") private String companyId;
    @Column(name = "interview_id") private String interviewId;
    @Column(name = "ctc") private double ctc;
    @Column(name = "base_salary") private double baseSalary;
    @Column(name = "bonus") private double bonus;
    @Column(name = "joining_date") private String joiningDate;
    @Column(name = "offer_valid_until") private String offerValidUntil;
    @Column(name = "offer_status") private String offerStatus;
    @Column(name = "offer_acceptance_date") private String offerAcceptanceDate;
    @Column(name = "remarks", length = 1000) private String remarks;

    public Offer() {}

    public Offer(String offerId, String studentId, String companyId, String interviewId,
                 double ctc, double baseSalary, double bonus, String joiningDate,
                 String offerValidUntil, String offerStatus, String offerAcceptanceDate, String remarks) {
        this.offerId = offerId; this.studentId = studentId; this.companyId = companyId;
        this.interviewId = interviewId; this.ctc = ctc; this.baseSalary = baseSalary;
        this.bonus = bonus; this.joiningDate = joiningDate; this.offerValidUntil = offerValidUntil;
        this.offerStatus = offerStatus; this.offerAcceptanceDate = offerAcceptanceDate; this.remarks = remarks;
    }

    public String getOfferId() { return offerId; }
    public void setOfferId(String offerId) { this.offerId = offerId; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getCompanyId() { return companyId; }
    public void setCompanyId(String companyId) { this.companyId = companyId; }
    public String getInterviewId() { return interviewId; }
    public void setInterviewId(String interviewId) { this.interviewId = interviewId; }
    public double getCtc() { return ctc; }
    public void setCtc(double ctc) { this.ctc = ctc; }
    public double getBaseSalary() { return baseSalary; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }
    public double getBonus() { return bonus; }
    public void setBonus(double bonus) { this.bonus = bonus; }
    public String getJoiningDate() { return joiningDate; }
    public void setJoiningDate(String joiningDate) { this.joiningDate = joiningDate; }
    public String getOfferValidUntil() { return offerValidUntil; }
    public void setOfferValidUntil(String offerValidUntil) { this.offerValidUntil = offerValidUntil; }
    public String getOfferStatus() { return offerStatus; }
    public void setOfferStatus(String offerStatus) { this.offerStatus = offerStatus; }
    public String getOfferAcceptanceDate() { return offerAcceptanceDate; }
    public void setOfferAcceptanceDate(String offerAcceptanceDate) { this.offerAcceptanceDate = offerAcceptanceDate; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}
