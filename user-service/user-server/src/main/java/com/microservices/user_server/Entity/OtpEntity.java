package com.microservices.user_server.Entity;


import jakarta.persistence.*;
        import java.time.LocalDateTime;

@Entity
@Table(name = "otp_table")
public class OtpEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mobile;
    private String otp;

    private LocalDateTime createdAt;
    private LocalDateTime expiryAt;

    private boolean verified;

    public OtpEntity() {}

    public OtpEntity(String mobile, String otp, LocalDateTime createdAt, LocalDateTime expiryAt) {
        this.mobile = mobile;
        this.otp = otp;
        this.createdAt = createdAt;
        this.expiryAt = expiryAt;
        this.verified = false;
    }

    // getters and setters
}