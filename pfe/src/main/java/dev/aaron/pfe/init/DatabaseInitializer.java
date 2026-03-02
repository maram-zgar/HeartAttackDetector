package dev.aaron.pfe.init;

import dev.aaron.pfe.node.Patient;
import dev.aaron.pfe.repo.PatientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
class DatabaseInitializer implements CommandLineRunner {

    private final PatientRepository patientRepository;

    DatabaseInitializer(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        List<Patient> patients = patientRepository.findAll();

        if (patients.isEmpty()) {
            patientRepository.saveAll(List.of(
                    new Patient(1L, "Aaron", "aaronborgi1@gmail.com", "Hospital 1"),
                    new Patient(2L, "Test Patient", "test@gmail.com", "Hospital 2")
            ));
        }
    }

}
