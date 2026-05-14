package com.odyssey.odyssey_academy_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "trainer")
public class Trainer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 200)
    private String qualification;

    @Column(length = 255)
    private String image;

    @Column(name = "is_active")
    private Boolean isActive = true;

    // Default Constructor
    public Trainer() {}

    // Getters
    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getQualification() {
        return qualification;
    }

    public String getImage() {
        return image;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    // Setters
    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}