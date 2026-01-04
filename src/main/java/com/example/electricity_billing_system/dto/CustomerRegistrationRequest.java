package com.example.electricity_billing_system.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CustomerRegistrationRequest {

    @NotBlank(message = "Please enter a valid Consumer Number.")
    @Pattern(regexp = "\\d{13}", message = "Please enter a valid Consumer Number.")
    private String consumerNumber;

    @NotBlank
    @Pattern(regexp = "^[A-Za-z ]+$", message = "Full name should contain only characters.")
    @Size(max = 50)
    private String fullName;

    @NotBlank
    @Size(min = 10, message = "Address is too short.")
    private String address;

    @NotBlank
    @Email(message = "Incorrect email format.")
    private String email;

    @NotBlank
    @Pattern(regexp = "\\d{10}", message = "Mobile number is invalid.")
    private String mobileNumber;

    @NotBlank
    private String customerType;

    @NotBlank
    private String electricalSection;

    @NotBlank
    @Size(min = 5, max = 20)
    private String userId;

    @NotBlank
    @Pattern(
        regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$",
        message = "Password must meet complexity requirements."
    )
    private String password;

    @NotBlank
    private String confirmPassword;
}
