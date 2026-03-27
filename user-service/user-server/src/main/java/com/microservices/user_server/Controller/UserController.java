package com.microservices.user_server.Controller;

import com.microservices.user_server.Entity.User;
import com.microservices.user_server.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/admin")
@CrossOrigin("*")
public class UserController {

    private final UserService userService;

    @GetMapping("/user-all-details")
    public Page<User> getAllUsers(
            @RequestParam(defaultValue = "desc") String sort,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "") String search,
            @RequestParam(defaultValue = "50") int paginate
    ) {
        return userService.getAllUsers(search, page, paginate, sort);
    }
}