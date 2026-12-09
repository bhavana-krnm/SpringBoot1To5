package com.example.Task10.Controller;

import org.springframework.web.bind.annotation.*;
import com.example.Task10.Entity.ServiceRecord;
import com.example.Task10.Service.ServiceRecordService;
import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServiceRecordController {
    private final ServiceRecordService service;

    public ServiceRecordController(ServiceRecordService service) {
        this.service=service;
    }

    @PostMapping
    public ServiceRecord addService(@RequestBody ServiceRecord record) {
        return service.addService(record);
    }

    @GetMapping
    public List<ServiceRecord> getAllServices() {
        return service.getAllServices();
    }

    @GetMapping("/{id}")
    public ServiceRecord getServiceById(@PathVariable int id) {
        return service.getServiceById(id);
    }

    @PutMapping("/{id}")
    public ServiceRecord updateService(@PathVariable int id,@RequestBody ServiceRecord record) {
        return service.updateService(id,record);
    }

    @DeleteMapping("/{id}")
    public String deleteService(@PathVariable int id) {
        if(service.deleteService(id)) {
            return "Service deleted successfully";
        }
        return "Service not found";
    }

    @GetMapping("/vehicle/{vehicleNumber}")
    public List<ServiceRecord> getByVehicleNumber(@PathVariable String vehicleNumber) {
        return service.getByVehicleNumber(vehicleNumber);
    }

    @GetMapping("/status/{status}")
    public List<ServiceRecord> getByServiceStatus(@PathVariable String status) {
        return service.getByServiceStatus(status);
    }

    @GetMapping("/cost/above5000")
    public List<ServiceRecord> getServicesAbove5000() {
        return service.getServicesAbove5000();
    }

    @PutMapping("/{id}/status")
    public ServiceRecord updateStatus(@PathVariable int id) {
        return service.updateStatus(id);
    }
}