package com.project.hostel_room_allotment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/report")
    public String reportPage(Model model) {

        model.addAttribute("occupancySummary", reportService.getOccupancySummary());
        model.addAttribute("maintenanceSummary", reportService.getMaintenanceSummary());

        return "report";
    }
}