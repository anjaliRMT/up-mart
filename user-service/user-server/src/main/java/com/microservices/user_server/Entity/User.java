package com.microservices.user_server.Entity;



import jakarta.persistence.*;
        import lombok.*;
        import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String designation;

    private String mobile;
    private String email;

    private String password;

    @Column(name = "plain_password")
    private String plainPassword;

    @Column(name = "mobile_verified_at")
    private LocalDateTime mobileVerifiedAt;

    @Column(name = "email_verified_at")
    private LocalDateTime emailVerifiedAt;

    @Column(name = "alternate_mobile")
    private String alternateMobile;

    @Column(name = "alternate_email")
    private String alternateEmail;

    @Column(name = "profile_image")
    private String profileImage;

    private String pincode;
    private String city;

    @Column(name = "city_id")
    private Long cityId;

    private String state;

    @Column(name = "state_id")
    private Long stateId;

    private String type;

    @Column(name = "type_id")
    private Long typeId;

    private String country;

    @Column(name = "house_no")
    private String houseNo;

    private String area;

    @Column(columnDefinition = "TEXT")
    private String address;

    private String locality;
    private String landmark;

    @Column(name = "company_name")
    private String companyName;

    private String website;
    private String gstin;
    private String pan;

    private Integer status = 1;

    @Column(columnDefinition = "TEXT")
    private String token;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}