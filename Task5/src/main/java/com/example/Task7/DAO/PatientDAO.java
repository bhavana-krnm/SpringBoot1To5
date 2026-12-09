package com.example.Task7.DAO;

import com.example.Task7.Entity.Patient;
import com.example.Task7.Repository.PatientRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class PatientDAO {
    private final PatientRepository repository;

    public PatientDAO(PatientRepository repository) {
        this.repository=repository;
    }

    public Patient save(Patient patient) {
        return repository.save(patient);
    }

    public List<Patient> findAll() {
        return repository.findAll();
    }

    public Optional<Patient> findById(int id) {
        return repository.findById(id);
    }

    public void delete(Patient patient) {
        repository.delete(patient);
    }

    public List<Patient> findByDoctorName(String doctorName) {
        return repository.findByDoctorName(doctorName);
    }

    public List<Patient> findByDisease(String disease) {
        return repository.findByDisease(disease);
    }

    public List<Patient> findByAgeGreaterThan(int age) {
        return repository.findByAgeGreaterThan(age);
    }
}