package com.microservices.user_server.Controller;




import com.microservices.user_server.DTO.SendOtpRequest;
import com.microservices.user_server.DTO.VerifyOtpRequest;
import com.microservices.user_server.Service.OtpService;
import com.microservices.user_server.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/msmeseller")
@CrossOrigin("*")
public class AuthController {

    private final OtpService otpService;
    private final JwtUtil jwtUtil;

    public AuthController(OtpService otpService, JwtUtil jwtUtil) {
        this.otpService = otpService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/send-otp")
    public ResponseEntity<?> sendOtp(@RequestBody SendOtpRequest request) {

//        boolean sent = otpService.sendOtp(request.getMobile());

        Map<String, Object> response = new HashMap<>();
//        response.put("success", sent);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody VerifyOtpRequest request) {

//        boolean verified = otpService.verifyOtp(request.getMobile(), request.getOtp());

        String token = jwtUtil.generateToken(request.getMobile());

        Map<String, Object> response = new HashMap<>();
//        response.put("success", verified);
        response.put("token", token);

        return ResponseEntity.ok(response);
    }
}