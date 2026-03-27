package com.masters.upMart_masters.repository;

import com.masters.upMart_masters.entity.MasterState;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MasterStateRepository extends JpaRepository<MasterState, Long> {
    List<MasterState> findByIsDeletedFalseOrderByIdDesc();
    List<MasterState> findByCountryIdAndIsDeletedFalseOrderByIdDesc(Long countryId);
}