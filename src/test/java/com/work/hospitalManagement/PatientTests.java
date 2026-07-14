package com.work.hospitalManagement;

import java.util.List;

import com.work.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.work.hospitalManagement.entity.Patient;
import com.work.hospitalManagement.repository.PatientRepository;

@SpringBootTest
public class PatientTests {
    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPaitentRepository() {
        List<Patient> paitentList = patientRepository.findAll();
        System.out.println(paitentList);
    }

    @Test
    public void testTransactionMethods() {
        Patient patient = patientService.getPatientById(1L);
        System.out.println(patient);
    }
}
