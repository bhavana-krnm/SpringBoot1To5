package com.example.Task10.Service;

import org.springframework.stereotype.Service;
import com.example.Task10.DAO.ServiceRecordDAO;
import com.example.Task10.Entity.ServiceRecord;
import java.util.List;

@Service
public class ServiceRecordService {
    private final ServiceRecordDAO dao;

    public ServiceRecordService(ServiceRecordDAO dao) {
        this.dao=dao;
    }

    public ServiceRecord addService(ServiceRecord record) {
        return dao.save(record);
    }

    public List<ServiceRecord> getAllServices() {
        return dao.findAll();
    }

    public ServiceRecord getServiceById(int id) {
        return dao.findById(id).orElse(null);
    }

    public ServiceRecord updateService(int id,ServiceRecord record) {
        ServiceRecord existing=dao.findById(id).orElse(null);

        if(existing==null) {
            return null;
        }

        record.setServiceId(id);
        return dao.save(record);
    }

    public boolean deleteService(int id) {
        ServiceRecord record=dao.findById(id).orElse(null);

        if(record==null) {
            return false;
        }

        dao.delete(record);
        return true;
    }

    public List<ServiceRecord> getByVehicleNumber(String vehicleNumber) {
        return dao.findByVehicleNumber(vehicleNumber);
    }

    public List<ServiceRecord> getByServiceStatus(String status) {
        return dao.findByServiceStatus(status);
    }

    public List<ServiceRecord> getServicesAbove5000() {
        return dao.findByServiceCostGreaterThan(5000);
    }

    public ServiceRecord updateStatus(int id) {
        ServiceRecord record=dao.findById(id).orElse(null);

        if(record==null) {
            return null;
        }

        if(record.getServiceStatus().equals("PENDING")) {
            record.setServiceStatus("COMPLETED");
            return dao.save(record);
        }

        return record;
    }
}