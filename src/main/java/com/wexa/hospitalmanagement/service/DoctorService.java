package com.wexa.hospitalmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wexa.hospitalmanagement.entity.Doctor;
import com.wexa.hospitalmanagement.repository.DoctorRepository;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    // Save Doctor
    public Doctor saveDoctor(Doctor doctor) {
        return doctorRepository.createDoctor(
                doctor.getName(),
                doctor.getSpecialization(),
                doctor.getExperience());
    }

    // Get All Doctors
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAllDoctors();
    }

    // Get Doctor By ID
    public Doctor getDoctorById(String doctorId) {
        return doctorRepository.findById(doctorId).orElse(null);
    }

    // Delete Doctor
    public void deleteDoctor(String doctorId) {
        doctorRepository.deleteById(doctorId);
    }
}