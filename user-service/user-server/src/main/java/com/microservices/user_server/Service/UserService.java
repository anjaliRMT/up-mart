package com.microservices.user_server.Service;

import com.microservices.user_server.Entity.User;
import com.microservices.user_server.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import  org.springframework.data.domain.Pageable;
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public Page<User> getAllUsers(String search, int page, int paginate, String sort) {

        Sort sorting = sort.equalsIgnoreCase("desc")
                ? Sort.by("id").descending()
                : Sort.by("id").ascending();

        Pageable pageable = PageRequest.of(page - 1, paginate, sorting);

        if (search == null || search.trim().isEmpty()) {
            return userRepository.findByDeletedAtIsNull(pageable);        }

        return userRepository.findByDeletedAtIsNullAndNameContainingIgnoreCase(search, pageable);
    }
}