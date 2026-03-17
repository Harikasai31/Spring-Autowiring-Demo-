package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id = 1;
    private String name = "Harika";
    private String gender = "Female";

    @Autowired   // 🔥 Injection happens here
    private Certification certification;

    public Student() {}

    public void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Gender: " + gender);

        System.out.println("\n--- Certification Details ---");
        certification.display();
    }
}