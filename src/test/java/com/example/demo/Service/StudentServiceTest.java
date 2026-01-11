package com.example.demo.Service;

import com.example.demo.Entity.Student;
import com.example.demo.Repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepo;

    @InjectMocks
    private StudentService studentService;


    @Test
    void testStudentFail() {
        Student student = new Student();
        student.setMarks(30);

        when(studentRepo.save(any(Student.class)))
                .thenAnswer(i -> i.getArguments()[0]);

        Student saved = studentService.saveStudent(student);
        assertEquals("FAIL", saved.getResult());

    }

    @Test
    void testSaveStudent() {
        Student student = new Student(1, "John");

        when(studentRepo.save(student)).thenReturn(student);

        Student savedStudent = studentService.saveStudent(student);

        assertNotNull(savedStudent);
        assertEquals("John", savedStudent.getName());
        verify(studentRepo, times(1)).save(student);
    }

    @Test
    void testGetAllStudents() {
        Student s1 = new Student(1, "John");
        Student s2 = new Student(2, "Alice");

        when(studentRepo.findAll()).thenReturn(Arrays.asList(s1, s2));

        List<Student> students = studentService.getAllStudents();

        assertEquals(2, students.size());
        verify(studentRepo, times(1)).findAll();

    }

    @Test
    void testGetStudentById_Success() {
        Student student = new Student(1, "John");

        when(studentRepo.findById(1)).thenReturn(Optional.of(student));

        Student result = studentService.getStudentById(1);

        assertEquals("John", result.getName());
        verify(studentRepo).findById(1);
    }

    @Test
    void testGetStudentById_NotFound() {
        when(studentRepo.findById(1)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> studentService.getStudentById(1)
        );

        assertEquals("Student not found with id: 1", exception.getMessage());
        verify(studentRepo).findById(1);
    }

    @Test
    void testDeleteStudent() {
        doNothing().when(studentRepo).deleteById(1);

        studentService.deleteStudent(1);

        verify(studentRepo, times(1)).deleteById(1);
    }
}
