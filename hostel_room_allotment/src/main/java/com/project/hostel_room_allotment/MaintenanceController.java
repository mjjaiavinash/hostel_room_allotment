package com.project.hostel_room_allotment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.http.ResponseEntity;
import java.util.List;

@Controller
@RequestMapping("/maintenance")
@CrossOrigin(origins = "*")
public class MaintenanceController {

    // FIX: Ensure the correct service is injected and clearly named
    @Autowired
    private MaintenanceService maintenanceService;

    // --- Web View Endpoint (Handles the Admin/Warden button click for /maintenance) ---
    @GetMapping
    public String maintenanceListView(Model model) {
        model.addAttribute("allRequests", maintenanceService.getAllRequests());
        return "maintenance_list_view";
    }

    // --- Web Action Endpoint (The Status Update Fix) ---

    /**
     * Handles status update from the Warden Dashboard button click.
     */
    @GetMapping("/update/{id}")
    public String updateStatusAction(
            @PathVariable int id,
            @RequestParam String status,
            RedirectAttributes redirectAttributes) {

        // FIX APPLIED: Calling updateStatus on the correct service instance
        MaintenanceRequest updatedRequest = maintenanceService.updateStatus(id, status);

        if (updatedRequest != null) {
            redirectAttributes.addFlashAttribute("successMessage",
                    "Request ID " + id + " status updated to " + status + ".");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Error: Request ID " + id + " not found or could not be updated.");
        }

        return "redirect:/warden_dashboard";
    }

    // --- REST API Endpoints ---
    @GetMapping("/api/all")
    @ResponseBody
    public List<MaintenanceRequest> getAllRequestsApi() {
        return maintenanceService.getAllRequests();
    }

    @PostMapping("/api")
    @ResponseBody
    public MaintenanceRequest addRequest(@RequestBody MaintenanceRequest request) {
        return maintenanceService.addRequest(request);
    }

    @PutMapping("/api/update/{id}")
    @ResponseBody
    public ResponseEntity<MaintenanceRequest> updateStatusApi(@PathVariable int id, @RequestParam String status) {
        // FIX APPLIED: Calling updateStatus on the correct service instance
        MaintenanceRequest updated = maintenanceService.updateStatus(id, status);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }
}