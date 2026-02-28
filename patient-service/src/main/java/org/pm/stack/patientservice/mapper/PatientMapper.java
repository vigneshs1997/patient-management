package org.pm.stack.patientservice.mapper;

import org.pm.stack.patientservice.dto.PatientRequestDTO;
import org.pm.stack.patientservice.dto.PatientResponseDTO;
import org.pm.stack.patientservice.model.Patient;

import java.time.LocalDate;

public class PatientMapper {
  public PatientResponseDTO toDto(Patient patient){
     PatientResponseDTO patientDto = new PatientResponseDTO();
     patientDto.setId(patient.getId().toString());
     patientDto.setName(patient.getName());
     patientDto.setEmail(patient.getEmail());
     patientDto.setAddress(patient.getAddress());
     patientDto.setDateOfBirth(patient.getDateOfBirth());
     return patientDto;
  }
  public static Patient toModel(PatientRequestDTO patientRequestDTO){
        Patient patient = new Patient();
        patient.setName(patientRequestDTO.getName());
        patient.setEmail(patientRequestDTO.getEmail());
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
        patient.setRegisteredDate(LocalDate.parse(patientRequestDTO.getRegisteredDate()));
        return patient;
  }
}
