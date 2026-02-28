package org.pm.stack.patientservice.service;

import org.pm.stack.patientservice.dto.PatientRequestDTO;
import org.pm.stack.patientservice.dto.PatientResponseDTO;
import org.pm.stack.patientservice.exception.EmailAlreadyExistsException;
import org.pm.stack.patientservice.exception.PatientNotFoundExcepton;
import org.pm.stack.patientservice.grpc.BillingServiceGrpcClient;
import org.pm.stack.patientservice.kafka.KafkaProducer;
import org.pm.stack.patientservice.mapper.PatientMapper;
import org.pm.stack.patientservice.model.Patient;
import org.pm.stack.patientservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class PatientService {
    private final PatientRepository patientRepository;
    private final BillingServiceGrpcClient billingServiceGrpcClient;
    private final KafkaProducer kafkaProducer;

    /*Dependency Injection because @Repository creates repo. object(bean) in spring container*/
    public PatientService(PatientRepository patientRepository,
                          BillingServiceGrpcClient billingServiceGrpcClient,
                          KafkaProducer kafkaProducer){
        this.patientRepository = patientRepository;
        this.billingServiceGrpcClient = billingServiceGrpcClient;
        this.kafkaProducer = kafkaProducer;
    }

    public List<PatientResponseDTO> getPatients () {
     List<Patient> patients = patientRepository.findAll();
     java.util.List<PatientResponseDTO> patientResponseDTOS = patients.stream()
             .map(patient -> new PatientMapper().toDto(patient)).toList();//we can also use shorthand operator
     return patientResponseDTOS;
    }

    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO){
        if(patientRepository.existsByEmail(patientRequestDTO.getEmail())){
            //Calling(Invoking) custom exception
            throw new EmailAlreadyExistsException("A patient with this email "+patientRequestDTO.getEmail()+" already exists");
        }
        Patient convertedPatient = PatientMapper.toModel(patientRequestDTO);
          Patient newPatient = patientRepository.save(convertedPatient);
        // Synchronous call
          billingServiceGrpcClient.createBillingAccount(newPatient.getId().toString(),
                  newPatient.getName(),newPatient.getEmail());
        // Async event
          kafkaProducer.sendEvent(newPatient);
        // An email address must be unique
        return new PatientMapper().toDto(newPatient);
    }
    public PatientResponseDTO updatePatient(UUID id, PatientRequestDTO patientRequestDTO){
        Patient patient =patientRepository.findById(id).orElseThrow(()-> new PatientNotFoundExcepton("Patient not found with ID: "+id));
        //ignore Email while searching
        if(patientRepository.existsByEmailAndIdNot(patientRequestDTO.getEmail(), id)){
            //Calling(Invoking) custom exception
            throw new EmailAlreadyExistsException("A patient with this email "+patientRequestDTO.getEmail()+" already exists");
        }
        patient.setName(patientRequestDTO.getName());
        patient.setEmail(patientRequestDTO.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
        patient.setEmail(patientRequestDTO.getEmail());

        Patient updatedPatient=patientRepository.save(patient);
        return new PatientMapper().toDto(updatedPatient);
    }
    public void deletePatient(UUID id){
        patientRepository.deleteById(id);
    }
}
