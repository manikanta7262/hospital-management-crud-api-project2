package com.wexa.hospitalmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wexa.hospitalmanagement.entity.Patient;
import com.wexa.hospitalmanagement.repository.PatientRepository;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    public Patient savePatient(Patient patient) {
        return patientRepository.createPatient(
                patient.getName(),
                patient.getAge(),
                patient.getGender());
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAllPatients();
    }

    

    // Get Patient By ID
    public Patient getPatientById(String patientId) {
        return patientRepository.findById(patientId).orElse(null);
    }

    // Delete Patient
    public void deletePatient(String patientId) {
        patientRepository.deleteById(patientId);
    }
}