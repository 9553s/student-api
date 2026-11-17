package com.extio.studentApi.Controller;


import com.extio.studentApi.Service.StudentService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    private  StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    public student creatStudent(@RequestBody )
}
