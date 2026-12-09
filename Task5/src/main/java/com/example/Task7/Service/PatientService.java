package com.example.Task7.Service;

import com.example.Task7.DAO.PatientDAO;
import com.example.Task7.Entity.Patient;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class PatientService {
    private final PatientDAO dao;

    public PatientService(PatientDAO dao) {
        this.dao=dao;
    }

    public Patient addPatient(Patient patient) {
        return dao.save(patient);
    }

    public List<Patient> getAllPatients() {
        return dao.findAll();
    }

    public Patient getPatientById(int id) {
        return dao.findById(id).orElse(null);
    }

    public Patient updatePatient(int id,Patient patient) {
        Patient existing=dao.findById(id).orElse(null);

        if(existing==null) {
            return null;
        }

        patient.setPatientId(id);
        return dao.save(patient);
    }

    public boolean deletePatient(int id) {
        Patient patient=dao.findById(id).orElse(null);

        if(patient==null) {
            return false;
        }

        dao.delete(patient);
        return true;
    }

    public List<Patient> getPatientsByDoctor(String doctorName) {
        return dao.findByDoctorName(doctorName);
    }

    public List<Patient> getPatientsByDisease(String disease) {
        return dao.findByDisease(disease);
    }

    public List<Patient> getPatientsAbove60() {
        return dao.findByAgeGreaterThan(60);
    }

    public Patient updateAdmissionDetails(int id,LocalDate admissionDate) {
        Patient patient=dao.findById(id).orElse(null);

        if(patient==null) {
            return null;
        }

        patient.setAdmissionDate(admissionDate);
        return dao.save(patient);
    }
}