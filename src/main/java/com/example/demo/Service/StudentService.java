package com.example.demo.Service;

import com.example.demo.Entity.Student;
import com.example.demo.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepo;

    public Student saveStudent(Student student) {
        if (student.getMarks() < 35)
        {
            student.setResult("FAIL");
        }
        else
        {
            student.setResult("PASS");
        }
        return studentRepo.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public void deleteStudent(int id)
    {
        studentRepo.deleteById(id);
    }

    public Student getStudentById(int id)
    {
        return studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }
}
