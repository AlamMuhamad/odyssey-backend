package com.odyssey.odyssey_academy_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "academy_stats")
public class AcademyStats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "admissions_count")
    private Integer admissionsCount = 0;

    @Column(name = "scholarships_count")
    private Integer scholarshipsCount = 0;

    @Column(name = "internships_count")
    private Integer internshipsCount = 0;

    @Column(name = "placements_count")
    private Integer placementsCount = 0;

    // Default Constructor
    public AcademyStats() {}

    // Getters
    public Integer getId() { return id; }
    public Integer getAdmissionsCount() { return admissionsCount; }
    public Integer getScholarshipsCount() { return scholarshipsCount; }
    public Integer getInternshipsCount() { return internshipsCount; }
    public Integer getPlacementsCount() { return placementsCount; }

    // Setters
    public void setId(Integer id) { this.id = id; }
    public void setAdmissionsCount(Integer admissionsCount) { this.admissionsCount = admissionsCount; }
    public void setScholarshipsCount(Integer scholarshipsCount) { this.scholarshipsCount = scholarshipsCount; }
    public void setInternshipsCount(Integer internshipsCount) { this.internshipsCount = internshipsCount; }
    public void setPlacementsCount(Integer placementsCount) { this.placementsCount = placementsCount; }
}