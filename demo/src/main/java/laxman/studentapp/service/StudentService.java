package laxman.studentapp.service;

import laxman.studentapp.model.Student;
import laxman.studentapp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Retrieve all students [cite: 40]
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Create a new student record and prevent duplicate emails [cite: 37, 62]
    public void saveStudent(Student student) throws Exception {
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new Exception("Student with this email already exists!"); // [cite: 67]
        }
        studentRepository.save(student); // [cite: 58]
    }
}
