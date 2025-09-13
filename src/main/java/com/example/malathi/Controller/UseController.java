package com.example.malathi.Controller;

import com.example.malathi.Service.UseService;
import com.example.malathi.model.Student;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UseController {
    @Autowired
    private UseService useService;

    @GetMapping("/get")
    public List<Student> getUsers() {
        return useService.getUsers();
    }

@PostMapping("/add")
    public Student adduser(@RequestBody Student user){
        return useService.adduser(user);
}

}





