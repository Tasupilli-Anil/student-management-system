package com.anil.studentmanagementsystem.Services;

import com.anil.studentmanagementsystem.Model.Address;
import com.anil.studentmanagementsystem.Model.Student;

import java.util.List;

public interface StudentServices {
    Student saveStudent(Student student);
    Student addAddressToStudent(Long studentId, Address address);
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    Student updateStudent(Long id, Student student);
    void deleteStudentById(Long id);
    void deleteAllStudents();
}
