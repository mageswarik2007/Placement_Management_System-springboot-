package com.placement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "applications")
public class Application {

    @Id
    @Column(name = "application_id") private String applicationId;
    @Column(name = "student_id") private String studentId;
    @Column(name = "company_id") private String companyId;
    @Column(name = "placement_drive_id") private String placementDriveId;
    @Column(name = "application_date") private String applicationDate;
    @Column(name = "status") private String status;
    @Column(name = "resume_path") private String resumePath;
    @Column(name = "cover_letter", length = 2000) private String coverLetter;
    @Column(name = "application_score") private double applicationScore;
    @Column(name = "review_comments", length = 1000) private String reviewComments;
    @Column(name = "rejection_reason", length = 1000) private String rejectionReason;
    @Column(name = "application_round") private int applicationRound;

    public Application() {}

    public Application(String applicationId, String studentId, String companyId,
                       String placementDriveId, String applicationDate, String status,
                       String resumePath, String coverLetter, double applicationScore,
                       String reviewComments, String rejectionReason, int applicationRound) {
        this.applicationId = applicationId; this.studentId = studentId; this.companyId = companyId;
        this.placementDriveId = placementDriveId; this.applicationDate = applicationDate;
        this.status = status; this.resumePath = resumePath; this.coverLetter = coverLetter;
        this.applicationScore = applicationScore; this.reviewComments = reviewComments;
        this.rejectionReason = rejectionReason; this.applicationRound = applicationRound;
    }

    public String getApplicationId() { return applicationId; }
    public void setApplicationId(String applicationId) { this.applicationId = applicationId; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getCompanyId() { return companyId; }
    public void setCompanyId(String companyId) { this.companyId = companyId; }
    public String getPlacementDriveId() { return placementDriveId; }
    public void setPlacementDriveId(String placementDriveId) { this.placementDriveId = placementDriveId; }
    public String getApplicationDate() { return applicationDate; }
    public void setApplicationDate(String applicationDate) { this.applicationDate = applicationDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getResumePath() { return resumePath; }
    public void setResumePath(String resumePath) { this.resumePath = resumePath; }
    public String getCoverLetter() { return coverLetter; }
    public void setCoverLetter(String coverLetter) { this.coverLetter = coverLetter; }
    public double getApplicationScore() { return applicationScore; }
    public void setApplicationScore(double applicationScore) { this.applicationScore = applicationScore; }
    public String getReviewComments() { return reviewComments; }
    public void setReviewComments(String reviewComments) { this.reviewComments = reviewComments; }
    public String getRejectionReason() { return rejectionReason; }
    public void setRejectionReason(String rejectionReason) { this.rejectionReason = rejectionReason; }
    public int getApplicationRound() { return applicationRound; }
    public void setApplicationRound(int applicationRound) { this.applicationRound = applicationRound; }
}
