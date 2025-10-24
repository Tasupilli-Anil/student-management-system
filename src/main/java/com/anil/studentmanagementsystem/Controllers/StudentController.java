package com.anil.studentmanagementsystem.Controllers;

import com.anil.studentmanagementsystem.Model.Address;
import com.anil.studentmanagementsystem.Model.Student;
import com.anil.studentmanagementsystem.Services.StudentServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")

public class StudentController {


    private final StudentServices studentServices;
    public StudentController(StudentServices studentServices) {
        this.studentServices = studentServices;
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentServices.saveStudent(student);
    }

    @PostMapping("/{studentId}/address")
    public Student addAddressToStudent(@PathVariable Long studentId, @RequestBody Address address) {
        return studentServices.addAddressToStudent(studentId, address);
    }

    @GetMapping
    public List<Student> findAllStudents() {
        return studentServices.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student findStudentById(@PathVariable Long id) {
        return studentServices.getStudentById(id);
    }

    @PutMapping("/{id}")
    public Student updateStudentById(@PathVariable Long id, @RequestBody Student student){
        return studentServices.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudentById(@PathVariable Long id){
        studentServices.deleteStudentById(id);
        return "Student with id: " + id + "has been deleted";
    }

    @DeleteMapping
    public String deleteAllStudents(){
        studentServices.deleteAllStudents();
        return "All students have been deleted";
    }

}
