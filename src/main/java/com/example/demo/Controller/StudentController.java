package com.example.demo.Controller;

import com.example.demo.Entity.Laptop;
import com.example.demo.Entity.Student;
import com.example.demo.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/add")
    public Student addStudent(@RequestBody Student student) {
        if (student.getLaptops() != null) {
            for (Laptop laptop : student.getLaptops()) {
                laptop.setStudent(student);
            }
        }
        return studentService.saveStudent(student);

    }


    @GetMapping("/all")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("get/{id}")
    public Student getStudentById(@PathVariable int id) {

        return studentService.getStudentById(id);
    }

    @PutMapping("/update/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student student) {
        Student existing = studentService.getStudentById(id);
        existing.setName(student.getName());
        existing.setMarks(student.getMarks());

        if (student.getAddress() != null) {
            existing.setAddress(student.getAddress());
        }

        if (student.getLaptops() != null) {
            for (Laptop laptop : student.getLaptops()) {
                laptop.setStudent(existing);
            }
            existing.setLaptops(student.getLaptops());
        }
        return studentService.saveStudent(existing);
    }


    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully";
    }


}
