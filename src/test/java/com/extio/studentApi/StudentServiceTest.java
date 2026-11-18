package com.extio.studentApi;

import com.extio.studentApi.Entity.Student;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.extio.studentApi.DTO.StudentResponse;
import com.extio.studentApi.Repository.StudentRepository;
import com.extio.studentApi.Service.StudentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;
    @InjectMocks
    private StudentService studentService;


    @Test
    void testGetAllStudents() {
        Student student1 = new Student();
        student1.setName("siddu");
        student1.setEmail("siddu@gmail.com");
        student1.setCourse("Java");

        Student student2 = new Student();
        student2.setName("praneeth");
        student2.setEmail("praneeth@gmail.com");
        student2.setCourse("spring boot");

        when(studentRepository.findAll()).thenReturn(List.of(student1, student2));


        //Act
        List<StudentResponse> result = studentService.getAllStudents();

        assertEquals(2, result.size());

        assertEquals("siddu", result.get(0).getName());
        assertEquals("siddu@gmail.com", result.get(0).getEmail());
        assertEquals("Java", result.get(0).getCourse());

        assertEquals("praneeth" ,result.get(1).getName());
        assertEquals("praneeth@gmail.com" , result.get(1).getEmail());
        assertEquals("spring boot" , result.get(1).getCourse());


        verify(studentRepository).findAll();
    }


    @Test
    void testGetStudentById(){
        Student student1 = new Student();
        UUID id = UUID.randomUUID();
        student1.setId(id);
        student1.setName("siddu");
        student1.setEmail("siddu@gmail.com");
        student1.setCourse("Java");



        when(studentRepository.findById(id)).thenReturn(Optional.of(student1));

        //act
        StudentResponse result = studentService.getStudentById(id);

        //
        assertEquals(id , result.getId());
        assertEquals("siddu", result.getName());
        assertEquals("siddu@gmail.com", result.getEmail());
        assertEquals("Java", result.getCourse());

        verify(studentRepository).findById(id);



    }







}
