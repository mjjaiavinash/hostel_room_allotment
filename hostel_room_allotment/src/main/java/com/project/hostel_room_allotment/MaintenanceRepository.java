package com.project.hostel_room_allotment;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintenanceRepository extends JpaRepository<MaintenanceRequest, Integer> {
    List<MaintenanceRequest> findByStatus(String status);
    List<MaintenanceRequest> findByStudent(User student);
}