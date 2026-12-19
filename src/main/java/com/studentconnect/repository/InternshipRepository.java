
package com.studentconnect.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.studentconnect.entity.Internship;

@Repository
public interface InternshipRepository extends JpaRepository<Internship, Long> {

    List<Internship> findByCompanyNameContainingIgnoreCase(String companyName);

    List<Internship> findByJobTitleContainingIgnoreCase(String jobTitle);

    List<Internship> findByLocationContainingIgnoreCase(String location);

    List<Internship> findByInternshipTypeIgnoreCase(String internshipType);

    List<Internship> findByDuration(String duration);

    List<Internship> findByStatusIgnoreCase(String status);

    List<Internship> findBySkillsRequiredContainingIgnoreCase(String skills);

    List<Internship> findByContactEmail(String contactEmail);
}
