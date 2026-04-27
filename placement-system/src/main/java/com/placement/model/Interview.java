package com.placement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "interviews")
public class Interview {

    @Id
    @Column(name = "interview_id") private String interviewId;
    @Column(name = "application_id") private String applicationId;
    @Column(name = "student_id") private String studentId;
    @Column(name = "company_id") private String companyId;
    @Column(name = "interview_date") private String interviewDate;
    @Column(name = "interview_time") private String interviewTime;
    @Column(name = "interview_mode") private String interviewMode;
    @Column(name = "interview_panel") private String interviewPanel;
    @Column(name = "interview_venue") private String interviewVenue;
    @Column(name = "interview_link") private String interviewLink;
    @Column(name = "result") private String result;
    @Column(name = "feedback", length = 2000) private String feedback;
    @Column(name = "questions_asked", length = 2000) private String questionsAsked;
    @Column(name = "ratings") private String ratings; // comma-separated

    public Interview() { this.questionsAsked = ""; this.ratings = ""; }

    public Interview(String interviewId, String applicationId, String studentId,
                     String companyId, String interviewDate, String interviewTime,
                     String interviewMode, String interviewPanel, String interviewVenue,
                     String interviewLink, String result, String feedback) {
        this.interviewId = interviewId; this.applicationId = applicationId;
        this.studentId = studentId; this.companyId = companyId;
        this.interviewDate = interviewDate; this.interviewTime = interviewTime;
        this.interviewMode = interviewMode; this.interviewPanel = interviewPanel;
        this.interviewVenue = interviewVenue; this.interviewLink = interviewLink;
        this.result = result; this.feedback = feedback;
        this.questionsAsked = ""; this.ratings = "";
    }

    public void addQuestion(String question) {
        if (questionsAsked == null || questionsAsked.isEmpty()) this.questionsAsked = question;
        else this.questionsAsked += "|" + question;
    }
    public void addRating(int rating) {
        if (ratings == null || ratings.isEmpty()) this.ratings = String.valueOf(rating);
        else this.ratings += "," + rating;
    }
    public double getAverageRating() {
        if (ratings == null || ratings.isEmpty()) return 0;
        String[] parts = ratings.split(",");
        double sum = 0;
        for (String p : parts) try { sum += Integer.parseInt(p.trim()); } catch(Exception ignored) {}
        return sum / parts.length;
    }
    public java.util.List<Integer> getRatingsList() {
        if (ratings == null || ratings.isEmpty()) return new java.util.ArrayList<>();
        java.util.List<Integer> list = new java.util.ArrayList<>();
        for (String r : ratings.split(",")) try { list.add(Integer.parseInt(r.trim())); } catch(Exception ignored) {}
        return list;
    }

    public String getInterviewId() { return interviewId; }
    public void setInterviewId(String interviewId) { this.interviewId = interviewId; }
    public String getApplicationId() { return applicationId; }
    public void setApplicationId(String applicationId) { this.applicationId = applicationId; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getCompanyId() { return companyId; }
    public void setCompanyId(String companyId) { this.companyId = companyId; }
    public String getInterviewDate() { return interviewDate; }
    public void setInterviewDate(String interviewDate) { this.interviewDate = interviewDate; }
    public String getInterviewTime() { return interviewTime; }
    public void setInterviewTime(String interviewTime) { this.interviewTime = interviewTime; }
    public String getInterviewMode() { return interviewMode; }
    public void setInterviewMode(String interviewMode) { this.interviewMode = interviewMode; }
    public String getInterviewPanel() { return interviewPanel; }
    public void setInterviewPanel(String interviewPanel) { this.interviewPanel = interviewPanel; }
    public String getInterviewVenue() { return interviewVenue; }
    public void setInterviewVenue(String interviewVenue) { this.interviewVenue = interviewVenue; }
    public String getInterviewLink() { return interviewLink; }
    public void setInterviewLink(String interviewLink) { this.interviewLink = interviewLink; }
    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }
    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }
    public String getQuestionsAsked() { return questionsAsked; }
    public void setQuestionsAsked(String questionsAsked) { this.questionsAsked = questionsAsked; }
    public String getRatings() { return ratings; }
    public void setRatings(String ratings) { this.ratings = ratings; }
}
