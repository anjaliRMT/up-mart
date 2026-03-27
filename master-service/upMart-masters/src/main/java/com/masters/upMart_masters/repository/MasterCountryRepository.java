package com.masters.upMart_masters.repository;



import com.masters.upMart_masters.entity.MasterCountry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MasterCountryRepository extends JpaRepository<MasterCountry, Long> {
    List<MasterCountry> findByIsDeletedFalseOrderByIdDesc();
}