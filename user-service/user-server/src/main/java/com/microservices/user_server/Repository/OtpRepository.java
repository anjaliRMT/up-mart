package com.microservices.user_server.Repository;




import com.microservices.user_server.Entity.OtpEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OtpRepository extends JpaRepository<OtpEntity, Long> {

    Optional<OtpEntity> findTopByMobileOrderByCreatedAtDesc(String mobile);
}