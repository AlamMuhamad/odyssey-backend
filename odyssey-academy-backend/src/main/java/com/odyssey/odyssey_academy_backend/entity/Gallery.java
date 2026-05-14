package com.odyssey.odyssey_academy_backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "gallery")
public class Gallery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 50)
    private String category;

    @Column(name = "image_path", nullable = false, length = 255)
    private String imagePath;

    @Column(name = "uploaded_date")
    private LocalDate uploadedDate = LocalDate.now();

    // Default Constructor
    public Gallery() {}

    // Getters
    public Integer getId() { return id; }
    public String getCategory() { return category; }
    public String getImagePath() { return imagePath; }
    public LocalDate getUploadedDate() { return uploadedDate; }

    // Setters
    public void setId(Integer id) { this.id = id; }
    public void setCategory(String category) { this.category = category; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
    public void setUploadedDate(LocalDate uploadedDate) { this.uploadedDate = uploadedDate; }
}