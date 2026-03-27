package com.masters.upMart_masters.repository;

import com.masters.upMart_masters.entity.MasterDistrict;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MasterDistrictRepository extends JpaRepository<MasterDistrict, Long> {
    List<MasterDistrict> findByIsDeletedFalseOrderByIdDesc();
    List<MasterDistrict> findByStateIdAndIsDeletedFalseOrderByIdDesc(Long stateId);
}