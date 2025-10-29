package com.project.hostel_room_allotment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import jakarta.transaction.Transactional;
import jakarta.persistence.EntityManager;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private RoomRepository roomRepository;
    @Autowired private MaintenanceRepository maintenanceRepository;

    @Autowired private EntityManager entityManager;

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        // --- 1. User Seeding (Save and retrieve objects) ---
        User admin = userRepository.findByEmail("admin@hostel.com");
        if (admin == null) { admin = userRepository.save(new User("System Admin", "admin@hostel.com", passwordEncoder.encode("admin123"), "ADMIN")); }

        User warden = userRepository.findByEmail("warden@hostel.com");
        if (warden == null) { warden = userRepository.save(new User("Head Warden", "warden@hostel.com", passwordEncoder.encode("warden123"), "WARDEN")); }

        User studentA = userRepository.findByEmail("student@hostel.com");
        if (studentA == null) { studentA = userRepository.save(new User("Test Student", "student@hostel.com", passwordEncoder.encode("student123"), "STUDENT")); }

        User studentB = userRepository.findByEmail("studentB@hostel.com");
        if (studentB == null) { studentB = userRepository.save(new User("Alice Smith", "studentB@hostel.com", passwordEncoder.encode("student123"), "STUDENT")); }

        User studentC = userRepository.findByEmail("studentC@hostel.com");
        if (studentC == null) { studentC = userRepository.save(new User("Bob Johnson", "studentC@hostel.com", passwordEncoder.encode("student123"), "STUDENT")); }

        User studentD = userRepository.findByEmail("studentD@hostel.com");
        if (studentD == null) { studentD = userRepository.save(new User("Charlie Brown", "studentD@hostel.com", passwordEncoder.encode("student123"), "STUDENT")); }

        entityManager.flush();

        // --- 2. Room Seeding (Save and retrieve objects) ---
        if (roomRepository.count() < 3) {
            // Room 1 - A-101
            Room room1 = new Room(); room1.setRoomNumber("A-101"); room1.setType("Single"); room1.setCapacity(1); room1.setCurrentOccupancy(0); roomRepository.save(room1);
            // Room 2 - B-205
            Room room2 = new Room(); room2.setRoomNumber("B-205"); room2.setType("Double"); room2.setCapacity(2); room2.setCurrentOccupancy(1); roomRepository.save(room2);
            // Room 3 - C-310
            Room room3 = new Room(); room3.setRoomNumber("C-310"); room3.setType("Triple"); room3.setCapacity(3); room3.setCurrentOccupancy(3); room3.setAvailable(false); roomRepository.save(room3);
        }

        // --- 3. Room Assignment (The Fix for unique rooms) ---
        Room roomA101 = roomRepository.findByRoomNumber("A-101");
        Room roomB205 = roomRepository.findByRoomNumber("B-205");
        Room roomC310 = roomRepository.findByRoomNumber("C-310");

        if (roomA101 != null && studentA.getAssignedRoom() == null) {
            studentA.setAssignedRoom(roomA101); // Student A gets A-101
            userRepository.save(studentA);
        }
        if (roomB205 != null && studentB.getAssignedRoom() == null) {
            studentB.setAssignedRoom(roomB205); // Student B gets B-205
            userRepository.save(studentB);
        }
        if (roomC310 != null && studentC.getAssignedRoom() == null) {
            studentC.setAssignedRoom(roomC310); // Student C gets C-310
            userRepository.save(studentC);
        }

        entityManager.flush();

        // --- 4. Maintenance Request Seeding (Link to students) ---

        if (maintenanceRepository.count() < 5) {
            // Sample requests using the newly assigned students:

            // Linked to Student B (Room B-205)
            MaintenanceRequest req1 = new MaintenanceRequest(); req1.setRoomNumber("B-205"); req1.setIssueDescription("Broken desk chair in study area."); req1.setStatus("PENDING"); req1.setStudent(studentB); maintenanceRepository.save(req1);

            // Linked to Student C (Room C-310)
            MaintenanceRequest req2 = new MaintenanceRequest(); req2.setRoomNumber("C-310"); req2.setIssueDescription("Light flickering constantly in bathroom."); req2.setStatus("IN_PROGRESS"); req2.setStudent(studentC); maintenanceRepository.save(req2);

            // Linked to Student D (Unassigned Room in this logic, but used for request)
            MaintenanceRequest req4 = new MaintenanceRequest(); req4.setRoomNumber("A-101"); req4.setIssueDescription("Door lock mechanism is jammed."); req4.setStatus("PENDING"); req4.setStudent(studentD); maintenanceRepository.save(req4);
        }
    }
}