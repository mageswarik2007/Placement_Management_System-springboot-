package com.placement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student extends Person {

    @Column(name = "roll_number")
    private String rollNumber;

    @Column(name = "branch")
    private String branch;

    @Column(name = "semester")
    private int semester;

    @Column(name = "cgpa")
    private double cgpa;

    @Column(name = "tenth_percentage")
    private int tenthPercentage;

    @Column(name = "twelfth_percentage")
    private int twelfthPercentage;

    @Column(name = "skills", length = 1000)
    private String skills; // comma-separated

    @Column(name = "resume_path")
    private String resumePath;

    @Column(name = "placement_status")
    private String placementStatus;

    @Column(name = "backlog_count")
    private int backlogCount;

    @Column(name = "college_email")
    private String collegeEmail;

    @Column(name = "parent_phone_number")
    private String parentPhoneNumber;

    @Column(name = "applied_companies", length = 1000)
    private String appliedCompanies; // comma-separated

    @Column(name = "interview_attended", length = 1000)
    private String interviewAttended; // comma-separated

    public Student() {
        this.placementStatus = "Not Placed";
        this.skills = "";
        this.appliedCompanies = "";
        this.interviewAttended = "";
        this.backlogCount = 0;
    }

    public Student(String personId, String firstName, String lastName, String email,
                   String phoneNumber, String address, String dateOfBirth, String gender,
                   String nationality, String bloodGroup, String aadharNumber, String panNumber,
                   String rollNumber, String branch, int semester, double cgpa,
                   int tenthPercentage, int twelfthPercentage, String collegeEmail,
                   String parentPhoneNumber) {
        super(personId, firstName, lastName, email, phoneNumber, address, dateOfBirth,
              gender, nationality, bloodGroup, aadharNumber, panNumber);
        this.rollNumber = rollNumber;
        this.branch = branch;
        this.semester = semester;
        this.cgpa = cgpa;
        this.tenthPercentage = tenthPercentage;
        this.twelfthPercentage = twelfthPercentage;
        this.collegeEmail = collegeEmail;
        this.parentPhoneNumber = parentPhoneNumber;
        this.skills = "";
        this.appliedCompanies = "";
        this.interviewAttended = "";
        this.placementStatus = "Not Placed";
        this.backlogCount = 0;
    }

    // Helper methods to manage comma-separated lists
    public java.util.List<String> getSkillsList() {
        if (skills == null || skills.isEmpty()) return new java.util.ArrayList<>();
        return new java.util.ArrayList<>(java.util.Arrays.asList(skills.split(",")));
    }

    public void addSkill(String skill) {
        if (skills == null || skills.isEmpty()) this.skills = skill.trim();
        else this.skills += "," + skill.trim();
    }

    public java.util.List<String> getAppliedCompaniesList() {
        if (appliedCompanies == null || appliedCompanies.isEmpty()) return new java.util.ArrayList<>();
        return new java.util.ArrayList<>(java.util.Arrays.asList(appliedCompanies.split(",")));
    }

    public void addAppliedCompany(String companyId) {
        if (appliedCompanies == null || appliedCompanies.isEmpty()) this.appliedCompanies = companyId;
        else this.appliedCompanies += "," + companyId;
    }

    public java.util.List<String> getInterviewAttendedList() {
        if (interviewAttended == null || interviewAttended.isEmpty()) return new java.util.ArrayList<>();
        return new java.util.ArrayList<>(java.util.Arrays.asList(interviewAttended.split(",")));
    }

    public boolean isEligibleForPlacement() {
        return cgpa >= 6.0 && backlogCount == 0;
    }

    // Getters and Setters
    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }
    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }
    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }
    public double getCgpa() { return cgpa; }
    public void setCgpa(double cgpa) { this.cgpa = cgpa; }
    public int getTenthPercentage() { return tenthPercentage; }
    public void setTenthPercentage(int tenthPercentage) { this.tenthPercentage = tenthPercentage; }
    public int getTwelfthPercentage() { return twelfthPercentage; }
    public void setTwelfthPercentage(int twelfthPercentage) { this.twelfthPercentage = twelfthPercentage; }
    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }
    public String getResumePath() { return resumePath; }
    public void setResumePath(String resumePath) { this.resumePath = resumePath; }
    public String getPlacementStatus() { return placementStatus; }
    public void setPlacementStatus(String placementStatus) { this.placementStatus = placementStatus; }
    public int getBacklogCount() { return backlogCount; }
    public void setBacklogCount(int backlogCount) { this.backlogCount = backlogCount; }
    public String getCollegeEmail() { return collegeEmail; }
    public void setCollegeEmail(String collegeEmail) { this.collegeEmail = collegeEmail; }
    public String getParentPhoneNumber() { return parentPhoneNumber; }
    public void setParentPhoneNumber(String parentPhoneNumber) { this.parentPhoneNumber = parentPhoneNumber; }
    public String getAppliedCompanies() { return appliedCompanies; }
    public void setAppliedCompanies(String appliedCompanies) { this.appliedCompanies = appliedCompanies; }
    public String getInterviewAttended() { return interviewAttended; }
    public void setInterviewAttended(String interviewAttended) { this.interviewAttended = interviewAttended; }

    @Override
    public String toString() {
        return "Student{rollNumber='" + rollNumber + "', name='" + getFullName() +
               "', branch='" + branch + "', cgpa=" + cgpa + ", placementStatus='" + placementStatus + "'}";
    }
}
