package com.wexa.hospitalmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wexa.hospitalmanagement.entity.Appointment;
import com.wexa.hospitalmanagement.repository.AppointmentRepository;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    public Appointment saveAppointment(Appointment appointment) {
        return appointmentRepository.createAppointment(
                appointment.getPatientName(),
                appointment.getDoctorName(),
                appointment.getAppointmentDate(),
                appointment.getStatus());
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAllAppointments();
    }

    public Appointment getAppointmentById(String id) {
        return appointmentRepository.findById(id).orElse(null);
    }

    public void deleteAppointment(String id) {
        appointmentRepository.deleteById(id);
    }
}