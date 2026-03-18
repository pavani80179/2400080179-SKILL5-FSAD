package com.example;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 501;
    private String name = "Spring Professional";
    private String dateOfCompletion = "2026-02-15";

    public void displayCertification() {
        System.out.println("Certification ID: " + id);
        System.out.println("Certification Name: " + name);
        System.out.println("Date Of Completion: " + dateOfCompletion);
    }
}