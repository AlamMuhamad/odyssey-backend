package com.odyssey.odyssey_academy_backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(length = 20)
    private String phone;

    @Column(columnDefinition = "TEXT")
    private String address;

    @Column(name = "registered_date")
    private LocalDate registeredDate = LocalDate.now();

    @Column(name = "scholarship_received")
    private Boolean scholarshipReceived = false;

    @Column(name = "internship_completed")
    private Boolean internshipCompleted = false;

    @Column(name = "job_placed")
    private Boolean jobPlaced = false;

    // Default Constructor
    public Student() {}

    // Getters
    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public LocalDate getRegisteredDate() {
        return registeredDate;
    }

    public Boolean getScholarshipReceived() {
        return scholarshipReceived;
    }

    public Boolean getInternshipCompleted() {
        return internshipCompleted;
    }

    public Boolean getJobPlaced() {
        return jobPlaced;
    }

    // Setters
    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setRegisteredDate(LocalDate registeredDate) {
        this.registeredDate = registeredDate;
    }

    public void setScholarshipReceived(Boolean scholarshipReceived) {
        this.scholarshipReceived = scholarshipReceived;
    }

    public void setInternshipCompleted(Boolean internshipCompleted) {
        this.internshipCompleted = internshipCompleted;
    }

    public void setJobPlaced(Boolean jobPlaced) {
        this.jobPlaced = jobPlaced;
    }
}