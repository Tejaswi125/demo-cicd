package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.demo.Entity.Student;
import com.example.demo.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

@SpringBootTest
public class StudentSteps {

    @Autowired
    private StudentService studentService;

    private Student student;
    private Student savedStudent;

    @Given("student name is {string} and marks are {int}")
    public void createStudent(String name, int marks) {
        student = new Student();
        student.setName(name);
        student.setMarks(marks);
    }

    @When("student is saved")
    public void saveStudent() {
        savedStudent = studentService.saveStudent(student);
    }

    @Then("student result should be {string}")
    public void verifyResult(String result) {
        assertEquals(result, savedStudent.getResult());
    }
}
