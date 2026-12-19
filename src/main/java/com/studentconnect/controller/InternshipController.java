
package com.studentconnect.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.studentconnect.entity.Internship;
import com.studentconnect.service.InternshipService;

@RestController
@RequestMapping("/api/internships")
@CrossOrigin(origins = "*")
public class InternshipController {

    @Autowired
    private InternshipService internshipService;

    // Add Internship
    @PostMapping
    public ResponseEntity<Internship> addInternship(
            @RequestBody Internship internship) {

        return new ResponseEntity<>(
                internshipService.addInternship(internship),
                HttpStatus.CREATED);
    }

    // Get All Internships
    @GetMapping
    public ResponseEntity<List<Internship>> getAllInternships() {
        return ResponseEntity.ok(internshipService.getAllInternships());
    }

    // Get Internship By ID
    @GetMapping("/{internshipId}")
    public ResponseEntity<Internship> getInternshipById(
            @PathVariable Long internshipId) {

        Internship internship =
                internshipService.getInternshipById(internshipId);

        if (internship != null) {
            return ResponseEntity.ok(internship);
        }

        return ResponseEntity.notFound().build();
    }

    // Update Internship
    @PutMapping("/{internshipId}")
    public ResponseEntity<Internship> updateInternship(
            @PathVariable Long internshipId,
            @RequestBody Internship internship) {

        Internship updatedInternship =
                internshipService.updateInternship(internshipId, internship);

        if (updatedInternship != null) {
            return ResponseEntity.ok(updatedInternship);
        }

        return ResponseEntity.notFound().build();
    }

    // Delete Internship
    @DeleteMapping("/{internshipId}")
    public ResponseEntity<String> deleteInternship(
            @PathVariable Long internshipId) {

        String result = internshipService.deleteInternship(internshipId);

        if (result.equals("Internship deleted successfully!")) {
            return ResponseEntity.ok(result);
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
    }

    // Search By Company
    @GetMapping("/search/company/{companyName}")
    public ResponseEntity<List<Internship>> searchByCompany(
            @PathVariable String companyName) {

        return ResponseEntity.ok(
                internshipService.searchByCompany(companyName));
    }

    // Search By Job Title
    @GetMapping("/search/job-title/{jobTitle}")
    public ResponseEntity<List<Internship>> searchByJobTitle(
            @PathVariable String jobTitle) {

        return ResponseEntity.ok(
                internshipService.searchByJobTitle(jobTitle));
    }

    // Search By Location
    @GetMapping("/location/{location}")
    public ResponseEntity<List<Internship>> getInternshipsByLocation(
            @PathVariable String location) {

        return ResponseEntity.ok(
                internshipService.getInternshipsByLocation(location));
    }

    // Filter By Internship Type
    @GetMapping("/type/{internshipType}")
    public ResponseEntity<List<Internship>> getInternshipsByType(
            @PathVariable String internshipType) {

        return ResponseEntity.ok(
                internshipService.getInternshipsByType(internshipType));
    }

    // Filter By Duration
    @GetMapping("/duration/{duration}")
    public ResponseEntity<List<Internship>> getInternshipsByDuration(
            @PathVariable String duration) {

        return ResponseEntity.ok(
                internshipService.getInternshipsByDuration(duration));
    }

    // Filter By Status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Internship>> getInternshipsByStatus(
            @PathVariable String status) {

        return ResponseEntity.ok(
                internshipService.getInternshipsByStatus(status));
    }

    // Search By Skills
    @GetMapping("/search/skills/{skills}")
    public ResponseEntity<List<Internship>> searchBySkills(
            @PathVariable String skills) {

        return ResponseEntity.ok(
                internshipService.searchBySkills(skills));
    }

    // Search By Contact Email
    @GetMapping("/contact/{contactEmail}")
    public ResponseEntity<List<Internship>> getInternshipsByContactEmail(
            @PathVariable String contactEmail) {

        return ResponseEntity.ok(
                internshipService.getInternshipsByContactEmail(contactEmail));
    }
}

