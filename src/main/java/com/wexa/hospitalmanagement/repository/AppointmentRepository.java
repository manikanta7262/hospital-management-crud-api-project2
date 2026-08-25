package com.wexa.hospitalmanagement.repository;

import java.util.List;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

import com.wexa.hospitalmanagement.entity.Appointment;

public interface AppointmentRepository extends Neo4jRepository<Appointment, String> {

    @Query("""
        CREATE (a:Appointment {
            appointmentId: randomUUID(),
            patientName: $patientName,
            doctorName: $doctorName,
            appointmentDate: $appointmentDate,
            status: $status
        })
        RETURN a
        """)
    Appointment createAppointment(
            @Param("patientName") String patientName,
            @Param("doctorName") String doctorName,
            @Param("appointmentDate") String appointmentDate,
            @Param("status") String status);

    @Query("MATCH (a:Appointment) RETURN a")
    List<Appointment> findAllAppointments();
}