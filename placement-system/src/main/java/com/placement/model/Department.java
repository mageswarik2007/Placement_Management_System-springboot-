package com.placement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "departments")
public class Department {

    @Id
    @Column(name = "department_id", nullable = false, unique = true)
    private String departmentId;
    @Column(name = "department_name") private String departmentName;
    @Column(name = "hod_name") private String hodName;
    @Column(name = "hod_email") private String hodEmail;
    @Column(name = "hod_phone") private String hodPhone;
    @Column(name = "established_year") private int establishedYear;
    @Column(name = "total_students") private int totalStudents;
    @Column(name = "total_faculty") private int totalFaculty;
    @Column(name = "building_location") private String buildingLocation;
    @Column(name = "total_classrooms") private int totalClassrooms;
    @Column(name = "accreditation_status") private String accreditationStatus;
    @Column(name = "average_placement_percentage") private double averagePlacementPercentage;
    @Column(name = "courses_offered", length = 1000) private String coursesOffered;
    @Column(name = "labs_available", length = 1000) private String labsAvailable;

    public Department() { this.coursesOffered = ""; this.labsAvailable = ""; }

    public Department(String departmentId, String departmentName, String hodName,
                      String hodEmail, String hodPhone, int establishedYear,
                      int totalStudents, int totalFaculty, String buildingLocation,
                      int totalClassrooms, String accreditationStatus,
                      double averagePlacementPercentage) {
        this.departmentId = departmentId; this.departmentName = departmentName;
        this.hodName = hodName; this.hodEmail = hodEmail; this.hodPhone = hodPhone;
        this.establishedYear = establishedYear; this.totalStudents = totalStudents;
        this.totalFaculty = totalFaculty; this.buildingLocation = buildingLocation;
        this.totalClassrooms = totalClassrooms; this.accreditationStatus = accreditationStatus;
        this.averagePlacementPercentage = averagePlacementPercentage;
        this.coursesOffered = ""; this.labsAvailable = "";
    }

    public void addCourse(String course) {
        if (coursesOffered == null || coursesOffered.isEmpty()) this.coursesOffered = course.trim();
        else this.coursesOffered += "," + course.trim();
    }
    public void addLab(String lab) {
        if (labsAvailable == null || labsAvailable.isEmpty()) this.labsAvailable = lab.trim();
        else this.labsAvailable += "," + lab.trim();
    }
    public java.util.List<String> getCoursesOfferedList() {
        if (coursesOffered == null || coursesOffered.isEmpty()) return new java.util.ArrayList<>();
        return new java.util.ArrayList<>(java.util.Arrays.asList(coursesOffered.split(",")));
    }

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }
    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }
    public String getHodName() { return hodName; }
    public void setHodName(String hodName) { this.hodName = hodName; }
    public String getHodEmail() { return hodEmail; }
    public void setHodEmail(String hodEmail) { this.hodEmail = hodEmail; }
    public String getHodPhone() { return hodPhone; }
    public void setHodPhone(String hodPhone) { this.hodPhone = hodPhone; }
    public int getEstablishedYear() { return establishedYear; }
    public void setEstablishedYear(int establishedYear) { this.establishedYear = establishedYear; }
    public int getTotalStudents() { return totalStudents; }
    public void setTotalStudents(int totalStudents) { this.totalStudents = totalStudents; }
    public int getTotalFaculty() { return totalFaculty; }
    public void setTotalFaculty(int totalFaculty) { this.totalFaculty = totalFaculty; }
    public String getBuildingLocation() { return buildingLocation; }
    public void setBuildingLocation(String buildingLocation) { this.buildingLocation = buildingLocation; }
    public int getTotalClassrooms() { return totalClassrooms; }
    public void setTotalClassrooms(int totalClassrooms) { this.totalClassrooms = totalClassrooms; }
    public String getAccreditationStatus() { return accreditationStatus; }
    public void setAccreditationStatus(String accreditationStatus) { this.accreditationStatus = accreditationStatus; }
    public double getAveragePlacementPercentage() { return averagePlacementPercentage; }
    public void setAveragePlacementPercentage(double averagePlacementPercentage) { this.averagePlacementPercentage = averagePlacementPercentage; }
    public String getCoursesOffered() { return coursesOffered; }
    public void setCoursesOffered(String coursesOffered) { this.coursesOffered = coursesOffered; }
    public String getLabsAvailable() { return labsAvailable; }
    public void setLabsAvailable(String labsAvailable) { this.labsAvailable = labsAvailable; }

    @Override
    public String toString() {
        return "Department{departmentId='" + departmentId + "', departmentName='" + departmentName +
               "', hodName='" + hodName + "', totalStudents=" + totalStudents + "}";
    }
}
