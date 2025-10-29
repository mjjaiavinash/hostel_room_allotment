package com.project.hostel_room_allotment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Collections;

@Controller
public class StudentController {

    @Autowired private UserService userService;
    @Autowired private MaintenanceService maintenanceService;

    // Existing GET method for dashboard
    @GetMapping("/student_dashboard")
    public String studentDashboard(Model model, Authentication authentication) {

        User student = userService.findUserByEmail(authentication.getName());

        if (student != null) {
            String roomNumber = student.getAssignedRoom() != null ? student.getAssignedRoom().getRoomNumber() : "Unassigned";

            model.addAttribute("student", student);
            model.addAttribute("currentRoom", roomNumber);
            model.addAttribute("myRequests", maintenanceService.getRequestsByStudent(student));
        } else {
            model.addAttribute("student", new User());
            model.addAttribute("currentRoom", "Error: User Data Missing");
            model.addAttribute("myRequests", Collections.emptyList());
        }

        return "student_dashboard";
    }

    /**
     * Handles the POST submission from the maintenance_request.html form.
     * This method is the one that was crashing.
     */
    @PostMapping("/maintenance_request")
    public String submitMaintenanceRequest(
            @RequestParam("roomNumber") String roomNumber,
            @RequestParam("issueDescription") String issueDescription,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        // 1. Get the authenticated User email
        String userEmail = authentication.getName();

        // 2. CRITICAL FIX: Fetch User object
        User student = userService.findUserByEmail(userEmail);

        if (student != null && "STUDENT".equals(student.getRole())) {

            // 3. Create and link request
            MaintenanceRequest request = new MaintenanceRequest();
            request.setRoomNumber(roomNumber);
            request.setIssueDescription(issueDescription);
            request.setStudent(student); // Link to the retrieved student object

            // 4. Save
            maintenanceService.addRequest(request);

            redirectAttributes.addFlashAttribute("successMessage", "Maintenance request submitted successfully!");
            return "redirect:/student_dashboard";
        }

        // Error handling if user is not found or is not a student
        redirectAttributes.addFlashAttribute("errorMessage", "Error: User session invalid or role incorrect. Could not submit request.");
        return "redirect:/student_dashboard";
    }
}