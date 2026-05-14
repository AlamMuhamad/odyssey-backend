package com.odyssey.odyssey_academy_backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "about_us")
public class AboutUs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "ceo_name", length = 100)
    private String ceoName;

    @Column(name = "founder_name", length = 100)
    private String founderName;

    @Column(name = "established_date")
    private LocalDate establishedDate;

    @Column(columnDefinition = "TEXT")
    private String address;

    @Column(length = 20)
    private String phone;

    @Column(length = 100)
    private String email;

    // Default Constructor
    public AboutUs() {}

    // Getters
    public Integer getId() { return id; }
    public String getDescription() { return description; }
    public String getCeoName() { return ceoName; }
    public String getFounderName() { return founderName; }
    public LocalDate getEstablishedDate() { return establishedDate; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }

    // Setters
    public void setId(Integer id) { this.id = id; }
    public void setDescription(String description) { this.description = description; }
    public void setCeoName(String ceoName) { this.ceoName = ceoName; }
    public void setFounderName(String founderName) { this.founderName = founderName; }
    public void setEstablishedDate(LocalDate establishedDate) { this.establishedDate = establishedDate; }
    public void setAddress(String address) { this.address = address; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
}