package com.anil.studentmanagementsystem.Services;

import com.anil.studentmanagementsystem.Model.Address;
import com.anil.studentmanagementsystem.Model.Student;
import com.anil.studentmanagementsystem.Repository.AddressRepository;
import com.anil.studentmanagementsystem.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImplementation implements StudentServices{

    public final StudentRepository studentRepository;

    public final AddressRepository addressRepository;

    public StudentServiceImplementation(StudentRepository studentRepository, AddressRepository addressRepository) {
        this.studentRepository = studentRepository;
        this.addressRepository = addressRepository;
    }

    public Student saveStudent(Student student)
    {
        return studentRepository.save(student);
    }

    public Student addAddressToStudent(Long studentId, Address address) {
        // Find student by ID
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id " + studentId));

        address.setStudent(student);

        // Save address first
        Address savedAddress = addressRepository.save(address);

        // Set address for student
        student.setAddress(savedAddress);

        // Save updated student
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents()
    {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return null;
    }

    public Student findStudentById(Long id)
    {
        return studentRepository.findById(id).orElse(null);
    }

    public Student updateStudent(Long id, Student studentDetails)
    {
        Student student = studentRepository.findById(id).orElse(null);
        if(student!=null)
        {
            student.setFirstName(studentDetails.getFirstName());
            student.setLastName(studentDetails.getLastName());
            student.setEmail(studentDetails.getEmail());
            student.setEnrollmentNumber(studentDetails.getEnrollmentNumber());
            return studentRepository.save(student);
        }
        return null;
    }

    public void deleteStudentById(Long id)
    {
        studentRepository.deleteById(id);
    }

    public void deleteAllStudents()
    {
        studentRepository.deleteAll();
    }
}
