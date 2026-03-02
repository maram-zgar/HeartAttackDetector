package dev.aaron.pfe.repo;

import dev.aaron.pfe.node.Patient;
import org.springframework.data.neo4j.repository.Neo4jRepository;

public interface PatientRepository extends Neo4jRepository<Patient, Long> {
}
