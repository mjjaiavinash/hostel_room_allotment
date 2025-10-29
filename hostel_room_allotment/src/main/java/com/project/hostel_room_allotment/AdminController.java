package com.project.hostel_room_allotment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    @Autowired private ReportService reportService;
    @Autowired private RoomService roomService;
    @Autowired private UserService userService;

    @GetMapping("/admin_dashboard")
    public String adminDashboard(Model model) {

        model.addAttribute("occupancySummary", reportService.getOccupancySummary());
        model.addAttribute("maintenanceSummary", reportService.getMaintenanceSummary());
        model.addAttribute("pendingRequests", reportService.getMaintenanceSummary().get("Pending"));

        return "admin_dashboard";
    }

    /**
     * FIX: Handles GET /rooms for the Room Management HTML View, accessed by both Admin and Warden.
     */
    @GetMapping("/rooms")
    public String roomManagementPage(Model model) {
        model.addAttribute("rooms", roomService.getAllRooms());
        model.addAttribute("users", userService.getAllUsers());

        return "room_management"; // Loads room_management.html
    }

    @GetMapping("/users")
    public String userManagementPage(Model model) {
        model.addAttribute("users", userService.getAllUsers());

        return "user_management";
    }
}