package com.wexa.hospitalmanagement.repository;

import java.util.List;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

import com.wexa.hospitalmanagement.entity.Medicine;

public interface MedicineRepository extends Neo4jRepository<Medicine, String> {

    @Query("""
        CREATE (m:Medicine {
            medicineId: randomUUID(),
            name: $name,
            company: $company,
            price: $price
        })
        RETURN m
        """)
    Medicine createMedicine(@Param("name") String name,
                            @Param("company") String company,
                            @Param("price") double price);

    @Query("MATCH (m:Medicine) RETURN m")
    List<Medicine> findAllMedicines();
}