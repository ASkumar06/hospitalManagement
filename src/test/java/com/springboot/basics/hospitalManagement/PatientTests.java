package com.springboot.basics.hospitalManagement;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.springboot.basics.hospitalManagement.entity.Patient;
import com.springboot.basics.hospitalManagement.repository.PatientRepository;

@SpringBootTest
public class PatientTests {
    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testGetAllPatients() {
        List<Patient> patients = patientRepository.findAll();
        System.out.println("Patients: " + patients);
        assertNotNull(patients);
    }
    @Test
    public void testSearchPatientByName(){
        List<Patient> patients = patientRepository.findByNameContaining("Ji");
        System.out.println("Patients: " + patients);
        assertNotNull(patients);
    }

    @Test
    public void testGetPatientByEmail(){
        Patient patient= patientRepository.findByEmail("raghavbajaj@gmail.com");
        System.out.println("Patient: " + patient);
        assertNotNull(patient);
    }

    @Test
    public void testGetPatientByNameNative(){
        Patient patient= patientRepository.findByNameNative("Raghav Bajaj");
        System.out.println("Patient: " + patient);
        assertNotNull(patient);
    }

    @Test
    public void testUpdatePatientName(){
        patientRepository.updatePatientName(1L,"Aarav Kumar");
        List<Patient> patients = patientRepository.findAllByOrderByIdAsc();
        System.out.println(patients);
    }



}
