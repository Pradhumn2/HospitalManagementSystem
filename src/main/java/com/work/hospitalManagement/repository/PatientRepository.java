package com.work.hospitalManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.work.hospitalManagement.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    
}
