package com.example.demo.Service;

import com.example.demo.Dto.Student;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class StudentService {

    List<Student> students = new ArrayList<>();

    public List<Student> addStudents( Student student, String action){
        if("new". equals(action)){
            students = new ArrayList<>();
        }
        students.add(student);
        return students;
    }
}
