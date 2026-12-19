
package com.studentconnect.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentconnect.entity.Internship;
import com.studentconnect.repository.InternshipRepository;

@Service
public class InternshipService {

    @Autowired
    private InternshipRepository internshipRepository;

    // Add Internship
    public Internship addInternship(Internship internship) {
        return internshipRepository.save(internship);
    }

    // Get All Internships
    public List<Internship> getAllInternships() {
        return internshipRepository.findAll();
    }

    // Get Internship By ID
    public Internship getInternshipById(Long internshipId) {
        return internshipRepository.findById(internshipId).orElse(null);
    }

    // Update Internship
    public Internship updateInternship(Long internshipId, Internship internship) {

        Optional<Internship> optionalInternship =
                internshipRepository.findById(internshipId);

        if (optionalInternship.isPresent()) {

            Internship existingInternship = optionalInternship.get();

            existingInternship.setCompanyName(internship.getCompanyName());
            existingInternship.setJobTitle(internship.getJobTitle());
            existingInternship.setDescription(internship.getDescription());
            existingInternship.setLocation(internship.getLocation());
            existingInternship.setInternshipType(internship.getInternshipType());
            existingInternship.setDuration(internship.getDuration());
            existingInternship.setStipend(internship.getStipend());
            existingInternship.setSkillsRequired(internship.getSkillsRequired());
            existingInternship.setApplicationLink(internship.getApplicationLink());
            existingInternship.setContactEmail(internship.getContactEmail());
            existingInternship.setStatus(internship.getStatus());

            return internshipRepository.save(existingInternship);
        }

        return null;
    }

    // Delete Internship
    public String deleteInternship(Long internshipId) {

        if (internshipRepository.existsById(internshipId)) {
            internshipRepository.deleteById(internshipId);
            return "Internship deleted successfully!";
        }

        return "Internship not found!";
    }

    // Search By Company
    public List<Internship> searchByCompany(String companyName) {
        return internshipRepository.findByCompanyNameContainingIgnoreCase(companyName);
    }

    // Search By Job Title
    public List<Internship> searchByJobTitle(String jobTitle) {
        return internshipRepository.findByJobTitleContainingIgnoreCase(jobTitle);
    }

    // Search By Location
    public List<Internship> getInternshipsByLocation(String location) {
        return internshipRepository.findByLocationContainingIgnoreCase(location);
    }

    // Search By Internship Type
    public List<Internship> getInternshipsByType(String internshipType) {
        return internshipRepository.findByInternshipTypeIgnoreCase(internshipType);
    }

    // Search By Duration
    public List<Internship> getInternshipsByDuration(String duration) {
        return internshipRepository.findByDuration(duration);
    }

    // Search By Status
    public List<Internship> getInternshipsByStatus(String status) {
        return internshipRepository.findByStatusIgnoreCase(status);
    }

    // Search By Skills
    public List<Internship> searchBySkills(String skills) {
        return internshipRepository.findBySkillsRequiredContainingIgnoreCase(skills);
    }

    // Search By Contact Email
    public List<Internship> getInternshipsByContactEmail(String contactEmail) {
        return internshipRepository.findByContactEmail(contactEmail);
    }
}

