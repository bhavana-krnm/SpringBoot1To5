package com.example.Task10.DAO;

import org.springframework.stereotype.Repository;
import com.example.Task10.Entity.ServiceRecord;
import com.example.Task10.Repository.ServiceRecordRepository;
import java.util.List;
import java.util.Optional;

@Repository
public class ServiceRecordDAO {
    private final ServiceRecordRepository repository;

    public ServiceRecordDAO(ServiceRecordRepository repository) {
        this.repository=repository;
    }

    public ServiceRecord save(ServiceRecord record) {
        return repository.save(record);
    }

    public List<ServiceRecord> findAll() {
        return repository.findAll();
    }

    public Optional<ServiceRecord> findById(int id) {
        return repository.findById(id);
    }

    public void delete(ServiceRecord record) {
        repository.delete(record);
    }

    public List<ServiceRecord> findByVehicleNumber(String vehicleNumber) {
        return repository.findByVehicleNumber(vehicleNumber);
    }

    public List<ServiceRecord> findByServiceStatus(String status) {
        return repository.findByServiceStatus(status);
    }

    public List<ServiceRecord> findByServiceCostGreaterThan(double cost) {
        return repository.findByServiceCostGreaterThan(cost);
    }
}