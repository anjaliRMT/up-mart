package com.microservices.user_server.Repository;



import com.microservices.user_server.Entity.User;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties;
import org.springframework.data.domain.*;
        import org.springframework.data.jpa.repository.JpaRepository;

import  org.springframework.data.domain.Pageable;
import java.util.Optional;


import com.microservices.user_server.Entity.User;
import org.springframework.data.domain.Page;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    Page<User> findByDeletedAtIsNull(Pageable pageable);

    Page<User> findByDeletedAtIsNullAndNameContainingIgnoreCase(String search, Pageable pageable);
}

