package com.extio.studentApi;

import com.extio.studentApi.DTO.StudentRequest;
import com.extio.studentApi.Entity.Student;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.extio.studentApi.DTO.StudentResponse;
import com.extio.studentApi.ExceptionHandling.EmailAlreadyExistsException;
import com.extio.studentApi.ExceptionHandling.StudentNotFoundException;
import com.extio.studentApi.Repository.StudentRepository;
import com.extio.studentApi.Service.StudentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.ArgumentMatchers.any;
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
    @Test
    void testCreateStudent(){

        StudentRequest request1 = new StudentRequest();

        request1.setName("siddu");
        request1.setEmail("siddu@gmail.com");
        request1.setCourse("Java");

        when(studentRepository.existsByEmail("siddu@gmail.com")).thenReturn(false);

        Student student1 = new Student();

        student1.setName("siddu");
        student1.setEmail("siddu@gmail.com");
        student1.setCourse("Java");

        when(studentRepository.save(any(Student.class))).thenReturn(student1);

        //Act
        StudentResponse result = studentService.createStudent(request1);

        //a
        assertEquals("siddu",result.getName());
        assertEquals("siddu@gmail.com" , result.getEmail());
        assertEquals("Java" , result.getCourse());


        verify(studentRepository).existsByEmail("siddu@gmail.com");
        verify(studentRepository).save(any(Student.class));
    }

    @Test
    void testUpdateStudent(){
        UUID id = UUID.randomUUID();

        // arrange
        Student student1 = new Student();
        student1.setId(id);
        student1.setName("old");
        student1.setEmail("old@gmailcom");
        student1.setCourse("Python");

        //Arrang

        StudentRequest request1 = new StudentRequest();
        request1.setName("siddu");
        request1.setEmail("siddu@gmail.com");
        request1.setCourse("Java");

        when(studentRepository.findById(id)).thenReturn(Optional.of(student1));

        when(studentRepository.save(any(Student.class))).thenReturn(student1);

        //act
        StudentResponse result = studentService.updateStudent(id, request1);

        assertEquals("siddu", result.getName());
        assertEquals("siddu@gmail.com", result.getEmail());
        assertEquals("Java", result.getCourse());

        verify(studentRepository).findById(id);
        verify(studentRepository).save(any(Student.class));



    }

    @Test
    void testDeleteStudent(){
        UUID id = UUID.randomUUID();

        // arrange
        Student student1 = new Student();
        student1.setId(id);
        student1.setName("old");
        student1.setEmail("old@gmailcom");
        student1.setCourse("Python");

        when(studentRepository.findById(id)).thenReturn(Optional.of(student1));


        //act
        studentService.deleteStudent(id);

        verify(studentRepository).findById(id);
        verify(studentRepository).delete(student1);





    }


    @Test
    void testGetStudentByIdNotFound(){
        UUID id = UUID.randomUUID();
        when(studentRepository.findById(id)).thenReturn(Optional.empty());

        //act + assert
        assertThrows(StudentNotFoundException.class, () -> {
            studentService.getStudentById(id);
        });

        //verify
        verify(studentRepository).findById(id);


    }


    @Test
    void testEmailAlreadyExistsException(){
        StudentRequest  student1 = new StudentRequest ();

        student1.setName("old");
        student1.setEmail("old@gmailcom");
        student1.setCourse("Python");

        when(studentRepository.existsByEmail("old@gmailcom")).thenReturn(true);

        assertThrows(EmailAlreadyExistsException.class, () -> {
            studentService.createStudent(student1);
        });

        verify(studentRepository).existsByEmail("old@gmailcom");


    }

    @Test
    void testStudentNotFound(){

        UUID id = UUID.randomUUID();
        StudentRequest request1 = new StudentRequest();
        request1.setName("siddu");
        request1.setEmail("siddu@gmail.com");
        request1.setCourse("Java");

        // arrange

        when(studentRepository.findById(id)).thenReturn(Optional.empty());

        // act  + assert
        assertThrows(StudentNotFoundException.class, () ->{
            studentService.updateStudent(id, request1 );


        });

        verify(studentRepository).findById(id);

    }








}
