package com.example.malathi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.apache.catalina.User;

@Entity
public class Student {
@Id

    Long id;
    String Name;
    Integer age;
    String dep;
    public Student(){

    }

    public Student(Long id, String name, Integer age, String dep) {
        this.id = id;
        Name = name;
        this.age = age;
        this.dep = dep;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return Name;
    }

    public Integer getAge() {
        return age;
    }

    public String getDep() {
        return dep;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        Name = name;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setDep(String dep) {
        this.dep = dep;
    }
}


