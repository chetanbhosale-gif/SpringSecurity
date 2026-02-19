package com.example.SpringSecurity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    List<Student> students=new ArrayList<>(List.of(new Student(1,"Chetan","AI"),new Student(2,"Raj","Machine Learning")));

    @GetMapping("students")
    public List<Student> getAllStudents(){
        return students;

    }

    @PostMapping("students")
    public void addStudent(@RequestBody  Student student){
        students.add(student);


    }


}
