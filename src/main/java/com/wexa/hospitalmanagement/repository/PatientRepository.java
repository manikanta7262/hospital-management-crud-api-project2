package com.wexa.hospitalmanagement.repository;

import java.util.List;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

import com.wexa.hospitalmanagement.entity.Patient;

public interface PatientRepository extends Neo4jRepository<Patient, String> {

    @Query("""
        CREATE (p:Patient {
            patientId: randomUUID(),
            name: $name,
            age: $age,
            gender: $gender
        })
        RETURN p
        """)
    Patient createPatient(@Param("name") String name,
                          @Param("age") int age,
                          @Param("gender") String gender);

    @Query("MATCH (p:Patient) RETURN p")
    List<Patient> findAllPatients();
}