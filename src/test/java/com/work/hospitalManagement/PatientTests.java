package com.work.hospitalManagement;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.work.hospitalManagement.entity.Patient;
import com.work.hospitalManagement.repository.PatientRepository;

@SpringBootTest
public class PatientTests {
    @Autowired
    private PatientRepository patientRepository;
    @Test
    public void testPaitentRepository() {
        List<Patient> paitentList = patientRepository.findAll();
        System.out.println(paitentList);
    }
}
