package com.project.hostel_room_allotment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class WardenController {

    @Autowired
    private MaintenanceService maintenanceService;

    @GetMapping("/warden_dashboard")
    public String wardenDashboard(Model model) {

        // Fetch only PENDING and IN_PROGRESS requests
        List<MaintenanceRequest> pendingRequests = maintenanceService.getRequestsByStatus("PENDING");
        List<MaintenanceRequest> inProgressRequests = maintenanceService.getRequestsByStatus("IN_PROGRESS");

        pendingRequests.addAll(inProgressRequests);
        model.addAttribute("requests", pendingRequests);

        // Current Demonstration Metrics
        model.addAttribute("occupiedRooms", 350);
        model.addAttribute("vacantRooms", 50);
        model.addAttribute("totalRooms", 400);
        model.addAttribute("totalStudents", 700);

        return "warden_dashboard";
    }
}