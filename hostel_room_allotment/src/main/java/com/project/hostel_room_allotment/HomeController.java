package com.project.hostel_room_allotment;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String homePage() {
        return "index";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/maintenance_request")
    public String maintenanceRequestPage() {
        return "maintenance_request";
    }

    @GetMapping("/redirect")
    public String redirectAfterLogin(Authentication authentication) {
        if (authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"))) {
            return "redirect:/admin_dashboard";
        } else if (authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_WARDEN"))) {
            return "redirect:/warden_dashboard";
        } else {
            return "redirect:/student_dashboard";
        }
    }
}