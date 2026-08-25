package com.wexa.hospitalmanagement.repository;

import java.util.List;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

import com.wexa.hospitalmanagement.entity.Doctor;

public interface DoctorRepository extends Neo4jRepository<Doctor, String> {

    @Query("""
        CREATE (d:Doctor {
            doctorId: randomUUID(),
            name: $name,
            specialization: $specialization,
            experience: $experience
        })
        RETURN d
        """)
    Doctor createDoctor(@Param("name") String name,
                        @Param("specialization") String specialization,
                        @Param("experience") int experience);

    @Query("MATCH (d:Doctor) RETURN d")
    List<Doctor> findAllDoctors();
}