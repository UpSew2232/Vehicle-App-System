package com.example.vehicleapp.service;

import com.example.vehicleapp.model.Vehicle;
import java.util.List;

public interface VehicleService {
    List<Vehicle> getVehiclesByServiceYear(int serviceYear);
    String getVehicleTypeByServiceId(Long serviceId);
    void deleteVehiclesByServiceYear(int serviceYear);
    Vehicle saveVehicle(Vehicle vehicle); // helper to add sample data via API
}
