package com.springboot.basics.hospitalManagement.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.springboot.basics.hospitalManagement.entity.Patient;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    //Derived query methods
    List<Patient> findByNameContaining(String keyword);

    Patient findByEmail(String email);

    //native queries
    @Query(value="select * from patient where name= :name", nativeQuery = true)
    Patient findByNameNative(@Param("name") String name);

    //jpql query
    @Modifying
    @Transactional
    @Query(value="update Patient p set p.name= :name where p.id= :id")
    void updatePatientName(@Param("id") Long id, @Param("name") String name);

    List<Patient> findAllByOrderByIdAsc();
}
