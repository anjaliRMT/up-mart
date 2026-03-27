package com.masters.upMart_masters.service.impl;


import com.masters.upMart_masters.dto.CreateCountryRequest;
import com.masters.upMart_masters.entity.MasterCountry;
import com.masters.upMart_masters.repository.MasterCountryRepository;
import com.masters.upMart_masters.service.MasterCountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MasterCountryServiceImpl implements MasterCountryService {

    private final MasterCountryRepository masterCountryRepository;

    @Override
    public MasterCountry createCountry(CreateCountryRequest request) {

        MasterCountry country = MasterCountry.builder()
                .countryName(request.getCountryName())
                .countryCode(request.getCountryCode())
                .isDeleted(false)
                .createdOn(LocalDateTime.now())
                .build();

        return masterCountryRepository.save(country);
    }

    @Override
    public List<MasterCountry> getAllCountries() {
        return masterCountryRepository.findByIsDeletedFalseOrderByIdDesc();
    }

    @Override
    public MasterCountry getCountryById(Long id) {
        return masterCountryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Country not found"));
    }

    @Override
    public MasterCountry deleteCountry(Long id) {
        MasterCountry country = getCountryById(id);
        country.setIsDeleted(true);
        country.setUpdatedOn(LocalDateTime.now());
        return masterCountryRepository.save(country);
    }
}