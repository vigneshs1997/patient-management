package org.pm.stack.patientservice.kafka;

import org.pm.stack.patientservice.model.Patient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import patient.events.PatientEvent;

@Service//Spring will create dependency or object in the spring container
public class KafkaProducer {
    private static final Logger log = LoggerFactory.getLogger(KafkaProducer.class);//producer added to kafka service

    private final KafkaTemplate<String, byte[]> kafkaTemplate;//Key and Value
    //dependency injection by the spring boot
    public KafkaProducer(KafkaTemplate<String, byte[]> kafkaTemplate){//constructor
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEvent(Patient patient){
        PatientEvent event =PatientEvent.newBuilder()
                .setPatientId(patient.getId().toString())
                .setName(patient.getName())
                .setEmail(patient.getEmail())
                .setEventType("PATIENT_CREATED")
                .build();
        try {
             kafkaTemplate.send("patient",event.toByteArray());
        }catch(Exception e){
          log.error("Error sending Patient Created Event: {}",event);
        }
    }

}
