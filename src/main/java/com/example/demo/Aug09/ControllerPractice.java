package com.example.demo.Aug09;

import com.example.demo.Dto.Student;
import com.example.demo.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Student")
public class ControllerPractice {

    @Autowired
    StudentService studentService;

    @GetMapping("/Hello/{lastName}")
    public String hello(@RequestParam("name") String name, @PathVariable("lastName") String lastName){
        return "hello "+ name + " " + lastName + "!";
    }

    @PostMapping("/add/{action}")
    public List<Student> addStudent(@RequestBody Student student, @PathVariable("action") String action){
        return studentService.addStudents(student, action);
    }


}
