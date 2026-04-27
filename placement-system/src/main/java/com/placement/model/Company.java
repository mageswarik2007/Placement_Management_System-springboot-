package com.placement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "companies")
public class Company {

    @Id
    @Column(name = "company_id", nullable = false, unique = true)
    private String companyId;

    @Column(name = "company_name")
    private String companyName;

    @Column(name = "industry")
    private String industry;

    @Column(name = "headquarters")
    private String headquarters;

    @Column(name = "founded_year")
    private int foundedYear;

    @Column(name = "website")
    private String website;

    @Column(name = "contact_person")
    private String contactPerson;

    @Column(name = "contact_email")
    private String contactEmail;

    @Column(name = "contact_phone")
    private String contactPhone;

    @Column(name = "min_cgpa_requirement")
    private double minCgpaRequirement;

    @Column(name = "min_tenth_percentage")
    private int minTenthPercentage;

    @Column(name = "min_twelfth_percentage")
    private int minTwelfthPercentage;

    @Column(name = "company_type")
    private String companyType;

    @Column(name = "required_skills", length = 1000)
    private String requiredSkills; // comma-separated

    @Column(name = "offered_roles", length = 1000)
    private String offeredRoles; // comma-separated

    public Company() {
        this.requiredSkills = "";
        this.offeredRoles = "";
    }

    public Company(String companyId, String companyName, String industry, String headquarters,
                   int foundedYear, String website, String contactPerson, String contactEmail,
                   String contactPhone, double minCgpaRequirement, int minTenthPercentage,
                   int minTwelfthPercentage, String companyType) {
        this.companyId = companyId;
        this.companyName = companyName;
        this.industry = industry;
        this.headquarters = headquarters;
        this.foundedYear = foundedYear;
        this.website = website;
        this.contactPerson = contactPerson;
        this.contactEmail = contactEmail;
        this.contactPhone = contactPhone;
        this.minCgpaRequirement = minCgpaRequirement;
        this.minTenthPercentage = minTenthPercentage;
        this.minTwelfthPercentage = minTwelfthPercentage;
        this.companyType = companyType;
        this.requiredSkills = "";
        this.offeredRoles = "";
    }

    public java.util.List<String> getRequiredSkillsList() {
        if (requiredSkills == null || requiredSkills.isEmpty()) return new java.util.ArrayList<>();
        return new java.util.ArrayList<>(java.util.Arrays.asList(requiredSkills.split(",")));
    }

    public void addRequiredSkill(String skill) {
        if (requiredSkills == null || requiredSkills.isEmpty()) this.requiredSkills = skill.trim();
        else this.requiredSkills += "," + skill.trim();
    }

    public java.util.List<String> getOfferedRolesList() {
        if (offeredRoles == null || offeredRoles.isEmpty()) return new java.util.ArrayList<>();
        return new java.util.ArrayList<>(java.util.Arrays.asList(offeredRoles.split(",")));
    }

    public void addOfferedRole(String role) {
        if (offeredRoles == null || offeredRoles.isEmpty()) this.offeredRoles = role.trim();
        else this.offeredRoles += "," + role.trim();
    }

    public boolean checkEligibility(Student student) {
        return student.getCgpa() >= minCgpaRequirement &&
               student.getTenthPercentage() >= minTenthPercentage &&
               student.getTwelfthPercentage() >= minTwelfthPercentage &&
               student.isEligibleForPlacement();
    }

    // Getters and Setters
    public String getCompanyId() { return companyId; }
    public void setCompanyId(String companyId) { this.companyId = companyId; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry; }
    public String getHeadquarters() { return headquarters; }
    public void setHeadquarters(String headquarters) { this.headquarters = headquarters; }
    public int getFoundedYear() { return foundedYear; }
    public void setFoundedYear(int foundedYear) { this.foundedYear = foundedYear; }
    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }
    public String getContactPerson() { return contactPerson; }
    public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }
    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }
    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
    public double getMinCgpaRequirement() { return minCgpaRequirement; }
    public void setMinCgpaRequirement(double minCgpaRequirement) { this.minCgpaRequirement = minCgpaRequirement; }
    public int getMinTenthPercentage() { return minTenthPercentage; }
    public void setMinTenthPercentage(int minTenthPercentage) { this.minTenthPercentage = minTenthPercentage; }
    public int getMinTwelfthPercentage() { return minTwelfthPercentage; }
    public void setMinTwelfthPercentage(int minTwelfthPercentage) { this.minTwelfthPercentage = minTwelfthPercentage; }
    public String getCompanyType() { return companyType; }
    public void setCompanyType(String companyType) { this.companyType = companyType; }
    public String getRequiredSkills() { return requiredSkills; }
    public void setRequiredSkills(String requiredSkills) { this.requiredSkills = requiredSkills; }
    public String getOfferedRoles() { return offeredRoles; }
    public void setOfferedRoles(String offeredRoles) { this.offeredRoles = offeredRoles; }

    @Override
    public String toString() {
        return "Company{companyId='" + companyId + "', companyName='" + companyName +
               "', industry='" + industry + "', contactEmail='" + contactEmail + "'}";
    }
}
