package com.masters.upMart_masters.controller;

import com.masters.upMart_masters.dto.ApiResponse;
import com.masters.upMart_masters.dto.CreateCountryRequest;
import com.masters.upMart_masters.entity.MasterCountry;
import com.masters.upMart_masters.service.MasterCountryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;



import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/master/country")
@RequiredArgsConstructor
public class MasterCountryController {

    private final MasterCountryService masterCountryService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<MasterCountry>> createCountry(
            @Valid @RequestBody CreateCountryRequest request
    ) {
        MasterCountry country = masterCountryService.createCountry(request);

        return ResponseEntity.ok(
                ApiResponse.<MasterCountry>builder()
                        .status(true)
                        .message("Country created successfully")
                        .data(country)
                        .build()
        );
    }

    @GetMapping("/list")
    public ResponseEntity<ApiResponse<List<MasterCountry>>> getAllCountries() {

        return ResponseEntity.ok(
                ApiResponse.<List<MasterCountry>>builder()
                        .status(true)
                        .message("Country list fetched successfully")
                        .data(masterCountryService.getAllCountries())
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<MasterCountry>> getCountryById(@PathVariable Long id) {

        return ResponseEntity.ok(
                ApiResponse.<MasterCountry>builder()
                        .status(true)
                        .message("Country fetched successfully")
                        .data(masterCountryService.getCountryById(id))
                        .build()
        );
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<MasterCountry>> deleteCountry(@PathVariable Long id) {

        return ResponseEntity.ok(
                ApiResponse.<MasterCountry>builder()
                        .status(true)
                        .message("Country deleted successfully")
                        .data(masterCountryService.deleteCountry(id))
                        .build()
        );
    }
}