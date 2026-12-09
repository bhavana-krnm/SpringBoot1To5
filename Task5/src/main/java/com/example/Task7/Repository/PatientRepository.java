package com.example.Task7.Repository;

import com.example.Task7.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient,Integer> {
    List<Patient> findByDoctorName(String doctorName);
    List<Patient> findByDisease(String disease);
    List<Patient> findByAgeGreaterThan(int age);
}