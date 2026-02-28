package org.pm.stack.analyticsservice.kafka;

import com.google.protobuf.InvalidProtocolBufferException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import patient.events.PatientEvent;

@Service
public class KafkaConsumer {

    private static final Logger log = LoggerFactory.getLogger(KafkaConsumer.class);

    //To connect KafkaConsumer to KafkaTopic
    @KafkaListener(topics = "patient", groupId = "analytics-service")
    public void consumeEvent(byte[] event){

        try {
            /*-----convert byte[] to PatientEvent Class------*/
            PatientEvent patientEvent = PatientEvent.parseFrom(event);
            /*-----Perform any business logic related to analytics here------*/
            log.info("Received Patient Event: [PatientId={}, PatientName={}, PatientEmail={}]"
                    ,patientEvent.getPatientId(),patientEvent.getName(),patientEvent.getEmail());
        } catch (InvalidProtocolBufferException e) {
            /*----The analytic-service gets problem if we throw the exception----*/
            log.error("Deserializing event error: {}", e.getMessage());
        }
    }
}
