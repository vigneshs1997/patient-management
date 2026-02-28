package org.pm.stack.patientservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.pm.stack.patientservice.dto.validators.CreatePatientValidationGroup;

public class PatientRequestDTO {
    @NotBlank(message = "Name is required")//works for create and update
    @Size(max = 100, message = "Name connot exceed 50 characters")
    private String name;

    @NotBlank(message = "Email is required")//works for create and update
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Address is required")//works for create and update
    private String address;

    @NotBlank(message = "Date of birth is required")//works for create and update
    private String dateOfBirth;

    @NotBlank(groups = CreatePatientValidationGroup.class, message = "Registered date is required")//works for create and update
    private String registeredDate;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getRegisteredDate() {
        return registeredDate;
    }

    public void setRegisteredDate(String registeredDate) {
        this.registeredDate = registeredDate;
    }
}
