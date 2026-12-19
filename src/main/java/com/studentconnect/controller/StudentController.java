
package com.studentconnect.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.studentconnect.entity.Student;
import com.studentconnect.service.StudentService;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // 1. Add Student
    @PostMapping
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {

        Student savedStudent = studentService.addStudent(student);

        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    // 2. Get All Students
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {

        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // 3. Get Student By ID
    @GetMapping("/{studentId}")
    public ResponseEntity<Student> getStudentById(
            @PathVariable Long studentId) {

        Student student = studentService.getStudentById(studentId);

        if (student != null) {
            return ResponseEntity.ok(student);
        }

        return ResponseEntity.notFound().build();
    }

    // 4. Update Student
    @PutMapping("/{studentId}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long studentId,
            @RequestBody Student student) {

        Student updatedStudent =
                studentService.updateStudent(studentId, student);

        if (updatedStudent != null) {
            return ResponseEntity.ok(updatedStudent);
        }

        return ResponseEntity.notFound().build();
    }

    // 5. Delete Student
    @DeleteMapping("/{studentId}")
    public ResponseEntity<String> deleteStudent(
            @PathVariable Long studentId) {

        String result = studentService.deleteStudent(studentId);

        if (result.equals("Student deleted successfully!")) {
            return ResponseEntity.ok(result);
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
    }

    // 6. Search Student By Email
    @GetMapping("/search/email/{email}")
    public ResponseEntity<Student> getStudentByEmail(
            @PathVariable String email) {

        Student student = studentService.getStudentByEmail(email);

        if (student != null) {
            return ResponseEntity.ok(student);
        }

        return ResponseEntity.notFound().build();
    }

    // 7. Search Student By Name
    @GetMapping("/search/name/{name}")
    public ResponseEntity<List<Student>> searchStudentByName(
            @PathVariable String name) {

        return ResponseEntity.ok(
                studentService.searchStudentByName(name));
    }

    // 8. Search Students By Department
    @GetMapping("/department/{department}")
    public ResponseEntity<List<Student>> getStudentsByDepartment(
            @PathVariable String department) {

        return ResponseEntity.ok(
                studentService.getStudentsByDepartment(department));
    }

    // 9. Search Students By Course
    @GetMapping("/course/{course}")
    public ResponseEntity<List<Student>> getStudentsByCourse(
            @PathVariable String course) {

        return ResponseEntity.ok(
                studentService.getStudentsByCourse(course));
    }
}
