package com.odyssey.odyssey_academy_backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "certification")
public class Certification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @Column(name = "issue_date")
    private LocalDate issueDate;

    @Column(name = "certificate_url", length = 255)
    private String certificateUrl;

    // Default Constructor
    public Certification() {}

    // Getters
    public Integer getId() { return id; }
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public LocalDate getIssueDate() { return issueDate; }
    public String getCertificateUrl() { return certificateUrl; }

    // Setters
    public void setId(Integer id) { this.id = id; }
    public void setStudent(Student student) { this.student = student; }
    public void setCourse(Course course) { this.course = course; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }
    public void setCertificateUrl(String certificateUrl) { this.certificateUrl = certificateUrl; }
}