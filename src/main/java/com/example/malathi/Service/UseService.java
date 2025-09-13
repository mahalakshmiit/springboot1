package com.example.malathi.Service;

import com.example.malathi.Repo.StudentRepository;
import com.example.malathi.model.Student;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UseService {
    @Autowired
    private StudentRepository userep;

    public Student adduser(Student user) {
        return userep.save(user);
    }


    public List<Student> getUsers(){
        return userep.findAll();
    }

}
