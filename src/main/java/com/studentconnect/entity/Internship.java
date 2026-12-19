
package com.studentconnect.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "internships")
public class Internship {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long internshipId;

    private String companyName;
    private String jobTitle;
    private String description;
    private String location;
    private String internshipType;
    private String duration;
    private String stipend;
    private String skillsRequired;
    private String applicationLink;
    private String contactEmail;
    private String status;

    public Internship() {
    }

    public Internship(Long internshipId, String companyName,
            String jobTitle, String description, String location,
            String internshipType, String duration, String stipend,
            String skillsRequired, String applicationLink,
            String contactEmail, String status) {

        this.internshipId = internshipId;
        this.companyName = companyName;
        this.jobTitle = jobTitle;
        this.description = description;
        this.location = location;
        this.internshipType = internshipType;
        this.duration = duration;
        this.stipend = stipend;
        this.skillsRequired = skillsRequired;
        this.applicationLink = applicationLink;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public Long getInternshipId() {
        return internshipId;
    }

    public void setInternshipId(Long internshipId) {
        this.internshipId = internshipId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getInternshipType() {
        return internshipType;
    }

    public void setInternshipType(String internshipType) {
        this.internshipType = internshipType;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getStipend() {
        return stipend;
    }

    public void setStipend(String stipend) {
        this.stipend = stipend;
    }

    public String getSkillsRequired() {
        return skillsRequired;
    }

    public void setSkillsRequired(String skillsRequired) {
        this.skillsRequired = skillsRequired;
    }

    public String getApplicationLink() {
        return applicationLink;
    }

    public void setApplicationLink(String applicationLink) {
        this.applicationLink = applicationLink;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

