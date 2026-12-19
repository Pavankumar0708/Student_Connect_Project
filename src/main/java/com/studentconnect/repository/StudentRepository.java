
package com.studentconnect.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.studentconnect.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Search student by email
    Student findByEmail(String email);

    // Search students by name
    java.util.List<Student> findByNameContainingIgnoreCase(String name);

    // Search students by department
    java.util.List<Student> findByDepartment(String department);

    // Search students by course
    java.util.List<Student> findByCourse(String course);
}
