package com.DoctorPatientBackend.docpat.model;

import jakarta.persistence.*;

@Entity
@Table(name = "doctor")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String degree;
    private String name;
    private String email;
    private String password;
    @Column(name = "specialty")
    private String specialty;

    private String experience;


    @Column(name = "about_description", columnDefinition = "TEXT")
    private String bio;

    // 7. Mapped 'consultationFee' field to SQL column 'fees'
    @Column(name = "fees")
    private int fees;

    // 8. Explicitly mapped camelCase fields (optional but good practice)
    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "address_line1")
    private String addressLine1;

    @Column(name = "address_line2")
    private String addressLine2;

    // Default constructor required by JPA
    public Doctor() {}

    // Constructor for data initialization
    public Doctor(Long id, String name, String email, String password, String specialty,
                  String degree, String experience, String bio, int fees,
                  String imageUrl, String addressLine1, String addressLine2) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.specialty = specialty;
        this.degree = degree;
        this.experience = experience;
        this.bio = bio;
        this.fees = fees;
        this.imageUrl = imageUrl;
        this.addressLine1 = addressLine1;
        this.addressLine2 = addressLine2;
    }

    // --- Getters and Setters (Use these to access properties) ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    // Getter/Setter for new 'degree' field
    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    // Specialty maps to specialization
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    // Bio maps to about_description
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    // ConsultationFee maps to fees
    public int getFees() { return fees; }
    public void setFees(int fees) { this.fees = fees; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getAddressLine1() { return addressLine1; }
    public void setAddressLine1(String addressLine1) { this.addressLine1 = addressLine1; }
    public String getAddressLine2() { return addressLine2; }
    public void setAddressLine2(String addressLine2) { this.addressLine2 = addressLine2; }
}
