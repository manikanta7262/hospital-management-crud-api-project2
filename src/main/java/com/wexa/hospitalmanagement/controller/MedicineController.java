package com.wexa.hospitalmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.wexa.hospitalmanagement.entity.Medicine;
import com.wexa.hospitalmanagement.service.MedicineService;

@RestController
@RequestMapping("/medicines")
public class MedicineController {

    @Autowired
    private MedicineService medicineService;

    // Create Medicine
    @PostMapping
    public Medicine addMedicine(@RequestBody Medicine medicine) {
        return medicineService.saveMedicine(medicine);
    }

    // Get All Medicines
    @GetMapping
    public List<Medicine> getAllMedicines() {
        return medicineService.getAllMedicines();
    }

    // Get Medicine By ID
    @GetMapping("/{id}")
    public Medicine getMedicineById(@PathVariable String id) {
        return medicineService.getMedicineById(id);
    }

    // Delete Medicine
    @DeleteMapping("/{id}")
    public void deleteMedicine(@PathVariable String id) {
        medicineService.deleteMedicine(id);
    }
    @PutMapping("/{id}")
    public Medicine updateMedicine(@PathVariable String id, @RequestBody Medicine medicine) {
        medicine.setMedicineId(id);
        return medicineService.saveMedicine(medicine);
    }
}