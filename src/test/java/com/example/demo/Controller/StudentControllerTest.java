package com.example.demo.Controller;
import com.example.demo.Entity.Student;
import com.example.demo.Service.StudentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService studentService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createStudent_shouldReturnCreatedStudent() throws Exception {
        Student student = new Student(1, "John");

        when(studentService.saveStudent(any(Student.class))).thenReturn(student);

        mockMvc.perform(post("/students/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John"));

        verify(studentService, times(1)).saveStudent(any(Student.class));
    }

    // getting all the students
    @Test
    void getAllStudents_shouldReturnList() throws Exception {
        Student s1 = new Student(1, "John");
        Student s2 = new Student(2, "Alice");

        when(studentService.getAllStudents()).thenReturn(Arrays.asList(s1, s2));

        mockMvc.perform(get("/students/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));

        verify(studentService).getAllStudents();
    }

    // get the student using ID
    @Test
    void getStudentById_shouldReturnStudent() throws Exception {
        Student student = new Student(1, "John");

        when(studentService.getStudentById(1)).thenReturn(student);

        mockMvc.perform(get("/students/get/{id}", 1))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John"));

        verify(studentService).getStudentById(1);
    }
    //Updating student using ID
    @Test
    void updateStudent_shouldReturnUpdatedStudent() throws Exception {
        Student existing = new Student(1, "John");
        Student updated = new Student(1, "Johnny");

        when(studentService.getStudentById(1)).thenReturn(existing);
        when(studentService.saveStudent(any(Student.class))).thenReturn(updated);

        mockMvc.perform(put("/students/update/{id}", 1)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Johnny"));
    }

    // Deleting the student value
    @Test
    void deleteStudent_shouldReturnOk() throws Exception {
        doNothing().when(studentService).deleteStudent(1);

        mockMvc.perform(delete("/students/delete/{id}", 1))
                .andExpect(status().isOk());

        verify(studentService).deleteStudent(1);
    }
}


