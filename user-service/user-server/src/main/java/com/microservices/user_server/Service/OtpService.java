package com.microservices.user_server.Service;



import com.microservices.user_server.Entity.OtpEntity;
import com.microservices.user_server.Repository.OtpRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class OtpService {

    private final OtpRepository otpRepository;

    public OtpService(OtpRepository otpRepository) {
        this.otpRepository = otpRepository;
    }

    public String generateOtp() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000); // 6 digit
        return String.valueOf(otp);
    }

//    public boolean sendOtp(String mobile) {
//
//        String otp = generateOtp();
//
//        LocalDateTime now = LocalDateTime.now();
//        LocalDateTime expiry = now.plusMinutes(5);
//
//        OtpEntity otpEntity = new OtpEntity(mobile, otp, now, expiry);
//        otpRepository.save(otpEntity);
//
//        // 🔥 Here integrate SMS API like Twilio, MSG91, Fast2SMS etc.
//        System.out.println("OTP for " + mobile + " is: " + otp);
//
//        return true;
//    }

//    public boolean verifyOtp(String mobile, String otp) {
//
//        OtpEntity latestOtp = otpRepository.findTopByMobileOrderByCreatedAtDesc(mobile)
//                .orElseThrow(() -> new RuntimeException("OTP not found"));
//
//        if (latestOtp.isVerified()) {
//            throw new RuntimeException("OTP already used");
//        }
//
//        if (LocalDateTime.now().isAfter(latestOtp.getExpiryAt())) {
//            throw new RuntimeException("OTP expired");
//        }
//
//        if (!latestOtp.getOtp().equals(otp)) {
//            throw new RuntimeException("Invalid OTP");
//        }
//
//        latestOtp.setVerified(true);
//        otpRepository.save(latestOtp);
//
//        return true;
//    }
}