package com.masters.upMart_masters.dto;



import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateCountryRequest {

    @NotBlank(message = "Country name is required")
    private String countryName;

    @NotBlank(message="Country code is required")
    private String countryCode;
}