package com.example.Task10.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Task10.Entity.ServiceRecord;
import java.util.List;

public interface ServiceRecordRepository extends JpaRepository<ServiceRecord,Integer> {
    List<ServiceRecord> findByVehicleNumber(String vehicleNumber);
    List<ServiceRecord> findByServiceStatus(String serviceStatus);
    List<ServiceRecord> findByServiceCostGreaterThan(double cost);
}