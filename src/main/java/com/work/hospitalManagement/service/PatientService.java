package com.work.hospitalManagement.service;

import com.work.hospitalManagement.entity.Patient;
import com.work.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    @Transactional
    public Patient getPatientById(Long id) {
        Patient patient = patientRepository.findById(id).orElseThrow();
        patient.setName("Updated Name");
        return patient;
    }
}
