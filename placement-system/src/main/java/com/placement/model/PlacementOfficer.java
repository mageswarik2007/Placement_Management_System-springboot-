package com.placement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "placement_officers")
public class PlacementOfficer extends Person {

    @Column(name = "employee_id") private String employeeId;
    @Column(name = "designation") private String designation;
    @Column(name = "department") private String department;
    @Column(name = "joining_date") private String joiningDate;
    @Column(name = "salary") private double salary;
    @Column(name = "office_location") private String officeLocation;
    @Column(name = "reporting_manager") private String reportingManager;
    @Column(name = "qualification") private String qualification;
    @Column(name = "experience_years") private int experienceYears;
    @Column(name = "specialization") private String specialization;
    @Column(name = "office_phone") private String officePhone;
    @Column(name = "office_email") private String officeEmail;
    @Column(name = "handled_companies", length = 1000) private String handledCompanies;
    @Column(name = "conducted_drives", length = 1000) private String conductedDrives;

    public PlacementOfficer() { this.handledCompanies = ""; this.conductedDrives = ""; }

    public PlacementOfficer(String personId, String firstName, String lastName, String email,
                            String phoneNumber, String address, String dateOfBirth, String gender,
                            String nationality, String bloodGroup, String aadharNumber, String panNumber,
                            String employeeId, String designation, String department, String joiningDate,
                            double salary, String officeLocation, String reportingManager,
                            String qualification, int experienceYears, String specialization,
                            String officePhone, String officeEmail) {
        super(personId, firstName, lastName, email, phoneNumber, address, dateOfBirth, gender,
              nationality, bloodGroup, aadharNumber, panNumber);
        this.employeeId = employeeId; this.designation = designation; this.department = department;
        this.joiningDate = joiningDate; this.salary = salary; this.officeLocation = officeLocation;
        this.reportingManager = reportingManager; this.qualification = qualification;
        this.experienceYears = experienceYears; this.specialization = specialization;
        this.officePhone = officePhone; this.officeEmail = officeEmail;
        this.handledCompanies = ""; this.conductedDrives = "";
    }

    public void addHandledCompany(String companyId) {
        if (handledCompanies == null || handledCompanies.isEmpty()) this.handledCompanies = companyId;
        else this.handledCompanies += "," + companyId;
    }
    public void addConductedDrive(String driveId) {
        if (conductedDrives == null || conductedDrives.isEmpty()) this.conductedDrives = driveId;
        else this.conductedDrives += "," + driveId;
    }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getJoiningDate() { return joiningDate; }
    public void setJoiningDate(String joiningDate) { this.joiningDate = joiningDate; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public String getOfficeLocation() { return officeLocation; }
    public void setOfficeLocation(String officeLocation) { this.officeLocation = officeLocation; }
    public String getReportingManager() { return reportingManager; }
    public void setReportingManager(String reportingManager) { this.reportingManager = reportingManager; }
    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }
    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public String getOfficePhone() { return officePhone; }
    public void setOfficePhone(String officePhone) { this.officePhone = officePhone; }
    public String getOfficeEmail() { return officeEmail; }
    public void setOfficeEmail(String officeEmail) { this.officeEmail = officeEmail; }
    public String getHandledCompanies() { return handledCompanies; }
    public void setHandledCompanies(String handledCompanies) { this.handledCompanies = handledCompanies; }
    public String getConductedDrives() { return conductedDrives; }
    public void setConductedDrives(String conductedDrives) { this.conductedDrives = conductedDrives; }
}
