package com.masters.upMart_masters.service;


import com.masters.upMart_masters.dto.CreateCountryRequest;
import com.masters.upMart_masters.entity.MasterCountry;

import java.util.List;

public interface MasterCountryService {

    MasterCountry createCountry(CreateCountryRequest request);

    List<MasterCountry> getAllCountries();

    MasterCountry getCountryById(Long id);

    MasterCountry deleteCountry(Long id);
}