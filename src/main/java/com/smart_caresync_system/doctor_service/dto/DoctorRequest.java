package com.smart_caresync_system.doctor_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DoctorRequest {

    @NotBlank(message = "{name.required}")
    private String name;

    @NotBlank(message = "{surname.required}")
    private String surname;

    @Size(min = 16, max = 16, message = "{ssn.length}")
    @Pattern(regexp = "^[A-Z]{6}\\d{2}[A-EHLMPR-T]{1}\\d{2}[A-Z]{1}\\d{3}[A-Z]{1}$", message = "{ssn.invalid}")
    private String ssn;

    @NotBlank(message = "{email.required}")
    @Email(message = "{email.invalid}")
    private String email;

    private String specialization;

    private String city;

    private String address;
}
