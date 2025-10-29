package com.project.hostel_room_allotment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportService {

    @Autowired
    private RoomRepository roomRepo;

    @Autowired
    private MaintenanceRepository maintenanceRepo;

    /**
     * Report 1: Occupancy Summary - Uses hardcoded values for demonstration
     * as requested, otherwise relies on empty DB queries.
     */
    public Map<String, Object> getOccupancySummary() {

        // --- HARDCODED VALUES FOR DEMONSTRATION (Based on user request) ---
        long totalRooms = 400;
        long availableCount = 50;

        // Calculation: 400 - 50 = 350
        long occupiedCount = totalRooms - availableCount;

        // Calculation: (350 / 400) * 100 = 87.5
        double occupancyRate = totalRooms > 0 ? (double)occupiedCount / totalRooms * 100 : 0;
        // --- END HARDCODED VALUES ---

        Map<String, Object> summary = new HashMap<>();
        summary.put("totalRooms", totalRooms);
        summary.put("occupiedCount", occupiedCount);
        summary.put("availableCount", availableCount);
        summary.put("occupancyRate", String.format("%.2f%%", occupancyRate));

        return summary;
    }

    /**
     * Report 2: Maintenance Summary - Kept relying on DB queries (which showed 3 requests in your image).
     */
    public Map<String, Long> getMaintenanceSummary() {
        long total = maintenanceRepo.count();
        long pending = maintenanceRepo.findByStatus("PENDING").size();
        long resolved = maintenanceRepo.findByStatus("RESOLVED").size();

        // Calculation for In_Progress
        long inProgress = total - pending - resolved;

        Map<String, Long> summary = new HashMap<>();
        summary.put("Total", total);
        summary.put("Pending", pending);
        summary.put("In_Progress", inProgress);
        summary.put("Resolved", resolved);

        return summary;
    }
}