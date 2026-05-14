package com.odyssey.odyssey_academy_backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "course")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private CourseCategory category;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "duration_months")
    private Integer durationMonths;

    @Column(name = "duration_text", length = 100)
    private String durationText;

    private BigDecimal fee;

    @Column(name = "read_more_link", length = 255)
    private String readMoreLink;

    @Column(name = "is_popular")
    private Boolean isPopular = false;

    @Column(length = 255)
    private String image;

    // Default Constructor
    public Course() {}

    // Getters
    public Integer getId() {
        return id;
    }

    public CourseCategory getCategory() {
        return category;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Integer getDurationMonths() {
        return durationMonths;
    }

    public String getDurationText() {
        return durationText;
    }

    public BigDecimal getFee() {
        return fee;
    }

    public String getReadMoreLink() {
        return readMoreLink;
    }

    public Boolean getIsPopular() {
        return isPopular;
    }

    public String getImage() {
        return image;
    }

    // Setters
    public void setId(Integer id) {
        this.id = id;
    }

    public void setCategory(CourseCategory category) {
        this.category = category;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDurationMonths(Integer durationMonths) {
        this.durationMonths = durationMonths;
    }

    public void setDurationText(String durationText) {
        this.durationText = durationText;
    }

    public void setFee(BigDecimal fee) {
        this.fee = fee;
    }

    public void setReadMoreLink(String readMoreLink) {
        this.readMoreLink = readMoreLink;
    }

    public void setIsPopular(Boolean isPopular) {
        this.isPopular = isPopular;
    }

    public void setImage(String image) {
        this.image = image;
    }
}