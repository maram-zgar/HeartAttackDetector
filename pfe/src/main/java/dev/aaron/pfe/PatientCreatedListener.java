package dev.aaron.pfe;

import dev.aaron.pfe.node.Patient;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
class PatientCreatedListener {

    private static final Logger log = LoggerFactory.getLogger(PatientCreatedListener.class);

    @KafkaListener(topics = "create-medicalfile", groupId = "medicalfile-group")
    public void handlePatientCreate(@Payload Map<String, Object> event) {
        Patient patient = extractPatientFromEvent(event);
        log.info("Patient created: {}", patient);
    }

    // In a util class or in the listener class
    private static Patient extractPatientFromEvent(Map<String, Object> event) {
        try {
            @SuppressWarnings("unchecked")
            var after = (Map<String, Object>) ((Map<String, Object>) event.get("event"))
                    .get("state");
            @SuppressWarnings("unchecked")
            var afterProps = (Map<String, Object>) after.get("after");

            @SuppressWarnings("unchecked")
            var patientProps = (Map<String, Object>) afterProps.get("properties");

            if (patientProps == null) return null;

            return new Patient(
                    ((Number) patientProps.get("id")).longValue(),
                    (String) patientProps.get("name"),
                    (String) patientProps.get("email"),
                    (String) patientProps.get("hospital")
            );
        } catch (Exception e) {
            log.error("Failed to extract patient", e);
            return null;
        }
    }
}
