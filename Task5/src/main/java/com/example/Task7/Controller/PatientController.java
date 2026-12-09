package com.example.Task7.Controller;

import com.example.Task7.Entity.Patient;
import com.example.Task7.Service.PatientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
    private final PatientService service;

    public PatientController(PatientService service) {
        this.service=service;
    }

    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return service.addPatient(patient);
    }

    @GetMapping
    public List<Patient> getAllPatients() {
        return service.getAllPatients();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPatientById(@PathVariable int id) {
        Patient patient=service.getPatientById(id);

        if(patient==null) {
            return ResponseEntity.status(404).body("Patient ID not found");
        }

        return ResponseEntity.ok(patient);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatePatient(@PathVariable int id,@RequestBody Patient patient) {
        Patient updated=service.updatePatient(id,patient);

        if(updated==null) {
            return ResponseEntity.status(404).body("Patient ID not found");
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePatient(@PathVariable int id) {
        if(!service.deletePatient(id)) {
            return ResponseEntity.status(404).body("Patient ID not found");
        }

        return ResponseEntity.ok("Patient deleted successfully");
    }

    @GetMapping("/doctor/{doctorName}")
    public List<Patient> getPatientsByDoctor(@PathVariable String doctorName) {
        return service.getPatientsByDoctor(doctorName);
    }

    @GetMapping("/disease/{disease}")
    public List<Patient> getPatientsByDisease(@PathVariable String disease) {
        return service.getPatientsByDisease(disease);
    }

    @GetMapping("/age/above60")
    public List<Patient> getPatientsAbove60() {
        return service.getPatientsAbove60();
    }

    @PatchMapping("/{id}/admission")
    public ResponseEntity<?> updateAdmissionDetails(
            @PathVariable int id,@RequestBody Map<String,String> data) {

        LocalDate date=LocalDate.parse(data.get("admissionDate"));
        Patient updated=service.updateAdmissionDetails(id,date);

        if(updated==null) {
            return ResponseEntity.status(404).body("Patient ID not found");
        }

        return ResponseEntity.ok(updated);
    }
}