package com.extio.studentApi;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import com.extio.studentApi.Controller.StudentController;
import com.extio.studentApi.DTO.StudentRequest;
import com.extio.studentApi.DTO.StudentResponse;
import com.extio.studentApi.Service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(StudentController.class)
public class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private StudentService studentService;

    @Test
    void testGetAllStudents() throws Exception {


        // arrange
        StudentResponse st1 = new StudentResponse(
                UUID.randomUUID(),
                "siddu",
                "siddu@gmail.com",
                "Java",
                LocalDateTime.now()
        );

        StudentResponse st2 = new StudentResponse(
                UUID.randomUUID(),
                "praneeth",
                "praneeth@gmail.com",
                "Spring boot",
                LocalDateTime.now()
        );


        when(studentService.getAllStudents()).thenReturn(List.of(st1,st2));

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("[0].name").value("siddu"))
                .andExpect(jsonPath("$[0].email").value("siddu@gmail.com"))
                .andExpect(jsonPath("$.[1].name").value("praneeth"))
                .andExpect(jsonPath("$[1].email").value("praneeth@gmail.com"));



    }

    @Test
    void GetStudentById() throws Exception{
        UUID id = UUID.randomUUID();
        StudentResponse st1 = new StudentResponse(
                id,
                "siddu",
                "siddu@gmail.com",
                "Java",
                LocalDateTime.now()
        );

        when(studentService.getStudentById(id)).thenReturn(st1);

        mockMvc.perform(get("/students/{id}",id))
                .andExpect((status().isOk()))

                .andExpect((jsonPath("$.name").value("siddu")))
                .andExpect(jsonPath("$.email").value("siddu@gmail.com"));


    }

    @Test
    void testPost() throws Exception {
        StudentRequest re1 = new StudentRequest();
            re1.setName("siddu");
            re1.setEmail("siddu@gmail.com");
            re1.setCourse("Java");

        StudentResponse response = new StudentResponse(
                UUID.randomUUID(),
                "siddu",
                "siddu@gmail.com",
                "Java",
                LocalDateTime.now()
        );

        when(studentService.createStudent(any(StudentRequest.class))).thenReturn(response);

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(re1)))


                .andExpect((status().isCreated()))

                .andExpect((jsonPath("$.name").value("siddu"))).andExpect(jsonPath("$.email").value("siddu@gmail.com"));


    }

    @Test
    void testPut() throws Exception {
        UUID id = UUID.randomUUID();
        StudentResponse st1 = new StudentResponse(
                id,
                "siddu",
                "siddu@gmail.com",
                "Java",
                LocalDateTime.now()
        );

        StudentRequest re1 = new StudentRequest();
        re1.setName("siddu");
        re1.setEmail("siddu@gmail.com");
        re1.setCourse("Java");

        when(studentService.updateStudent(eq(id),any(StudentRequest.class))).thenReturn(st1);

        mockMvc.perform(put("/students/{id}",id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(re1))
        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("siddu"))
                .andExpect(jsonPath("$.email").value("siddu@gmail.com"));


    }

    @Test
    void testDelete() throws Exception{

        // Arrange
        UUID id = UUID.randomUUID();

        // Act + Assert
        mockMvc.perform(delete("/students/{id}" , id))
                .andExpect(status().isNoContent());

        // Verify
        verify(studentService).deleteStudent(id);



    }



}
