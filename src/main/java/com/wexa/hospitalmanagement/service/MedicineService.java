package com.wexa.hospitalmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wexa.hospitalmanagement.entity.Medicine;
import com.wexa.hospitalmanagement.repository.MedicineRepository;

@Service
public class MedicineService {

    @Autowired
    private MedicineRepository medicineRepository;

    // Save Medicine
    public Medicine saveMedicine(Medicine medicine) {
        return medicineRepository.createMedicine(
                medicine.getName(),
                medicine.getCompany(),
                medicine.getPrice());
    }

    // Get All Medicines
    public List<Medicine> getAllMedicines() {
        return medicineRepository.findAllMedicines();
    }

    // Get Medicine By ID
    public Medicine getMedicineById(String medicineId) {
        return medicineRepository.findById(medicineId).orElse(null);
    }

    // Delete Medicine
    public void deleteMedicine(String medicineId) {
        medicineRepository.deleteById(medicineId);
    }
}
