package org.pm.stack.patientservice.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.groups.Default;
import org.pm.stack.patientservice.dto.PatientRequestDTO;
import org.pm.stack.patientservice.dto.PatientResponseDTO;
import org.pm.stack.patientservice.dto.validators.CreatePatientValidationGroup;
import org.pm.stack.patientservice.service.PatientService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
@CrossOrigin(origins = "*") // allow all (DEV only)
@RestController
@RequestMapping("/patients") // http://localhost:8082/patients
@Tag(name = "Patient", description = "API for managing Patients")//swagger UI
public class PatientController {

    private final PatientService patientService;

    /*Dependency Injection because @Service creates service. object in spring container*/
    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    @Operation(summary = "Get Patients")//swagger UI
    public ResponseEntity<List<PatientResponseDTO>> getPatient() {
        List<PatientResponseDTO> patientResponseDTOS = patientService.getPatients();
        return ResponseEntity.ok().body(patientResponseDTOS);
    }

    @PostMapping
    @Operation(summary = "Create a new patient")
    public ResponseEntity<PatientResponseDTO> createPatient(@Validated({Default.class, CreatePatientValidationGroup.class}) @RequestBody PatientRequestDTO patientRequestDTO) {
        /*@Valid on PatientRequestDTO based on validation given to each field of the PatientRequestDTO*/
        /*If @Valid is not enabled,Internal server error will be thrown and (@Valid == @Validated but also some additional checks)*/
        PatientResponseDTO patientResponseDTO = patientService.createPatient(patientRequestDTO);
        return ResponseEntity.ok().body(patientResponseDTO);
    }

    //localhost:8082/patients/12345-12345-12345
    @PutMapping("/{id}")
    @Operation(summary = "Update the existing patient by ID")
    public ResponseEntity<PatientResponseDTO> updatePatient(@PathVariable UUID id, @Validated({Default.class}) @RequestBody PatientRequestDTO patientRequestDTO) {
        /*@Valid on PatientRequestDTO based on validation given to each field of the PatientRequestDTO.*/
        /*If @Valid is not enabled,Internal server error(500) will be thrown*/
        PatientResponseDTO patientResponseDTO = patientService.updatePatient(id, patientRequestDTO);
        return ResponseEntity.ok().body(patientResponseDTO);
    }
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete the existing patient by ID")
    public ResponseEntity<Void> deletePatient(@PathVariable UUID id){
        patientService.deletePatient(id);
        //204 - success but noContent to display
        return ResponseEntity.noContent().build();
    }
}
