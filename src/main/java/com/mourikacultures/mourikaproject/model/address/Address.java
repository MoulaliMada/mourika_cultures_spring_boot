package com.mourikacultures.mourikaproject.model.address;

import com.mourikacultures.mourikaproject.model.customer.Customer;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Full name is required")
    private String fullName;

    private String alternatePhoneNumber;

    @NotBlank(message = "Pincode is required")
    private String pinCode;

    @NotBlank(message = "District is required")
    private String district;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "State is required")
    private String state;

    @NotBlank(message = "House/Building name is required")
    private String houseNoBuildingName;

    @NotBlank(message = "Road/Area/Colony is required")
    private String roadNameAreaColoney;

    private String nearbyLandmark;

    @NotNull(message = "Primary flag is required")
    private Boolean isItPrimary;

    @Enumerated(EnumType.STRING)
    private AddressType typeOfAddress;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;
}
