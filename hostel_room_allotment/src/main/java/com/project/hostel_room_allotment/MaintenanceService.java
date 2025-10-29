package com.project.hostel_room_allotment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MaintenanceService {

    @Autowired
    private MaintenanceRepository repo;

    public MaintenanceRequest addRequest(MaintenanceRequest request) {
        request.setStatus("PENDING");
        return repo.save(request);
    }

    public List<MaintenanceRequest> getAllRequests() {
        return repo.findAll();
    }

    public MaintenanceRequest updateStatus(int id, String status) {
        MaintenanceRequest req = repo.findById(id).orElse(null);
        if (req != null) {
            req.setStatus(status.toUpperCase());
            repo.save(req);
        }
        return req;
    }

    public List<MaintenanceRequest> getRequestsByStatus(String status) {
        return repo.findByStatus(status.toUpperCase());
    }

    public List<MaintenanceRequest> getRequestsByStudent(User student) {
        return repo.findByStudent(student);
    }
}