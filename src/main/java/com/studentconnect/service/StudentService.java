
package com.studentconnect.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentconnect.entity.Student;
import com.studentconnect.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // 1. Add Student
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // 2. Get All Students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // 3. Get Student By ID
    public Student getStudentById(Long studentId) {
        return studentRepository.findById(studentId)
                .orElse(null);
    }

    // 4. Update Student
    public Student updateStudent(Long studentId, Student student) {

        Student existingStudent = studentRepository
                .findById(studentId)
                .orElse(null);

        if (existingStudent != null) {

            existingStudent.setName(student.getName());
            existingStudent.setEmail(student.getEmail());
            existingStudent.setPhoneNumber(student.getPhoneNumber());
            existingStudent.setDepartment(student.getDepartment());
            existingStudent.setCourse(student.getCourse());
            existingStudent.setYear(student.getYear());

            return studentRepository.save(existingStudent);
        }

        return null;
    }

    // 5. Delete Student
    public String deleteStudent(Long studentId) {

        if (studentRepository.existsById(studentId)) {

            studentRepository.deleteById(studentId);

            return "Student deleted successfully!";
        }

        return "Student not found!";
    }

    // 6. Search Student By Email
    public Student getStudentByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    // 7. Search Student By Name
    public List<Student> searchStudentByName(String name) {
        return studentRepository
                .findByNameContainingIgnoreCase(name);
    }

    // 8. Search Student By Department
    public List<Student> getStudentsByDepartment(String department) {
        return studentRepository.findByDepartment(department);
    }

    // 9. Search Student By Course
    public List<Student> getStudentsByCourse(String course) {
        return studentRepository.findByCourse(course);
    }
}
