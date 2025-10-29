package com.project.hostel_room_allotment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import java.util.List;

@Service
public class RoomService {

    @Autowired private RoomRepository repo;
    @Autowired private UserService userService;

    public List<Room> getAllRooms() {
        return repo.findAll();
    }

    public Room addRoom(Room room) {
        if (room.getCapacity() > 0) {
            room.setAvailable(room.getCurrentOccupancy() < room.getCapacity());
        }
        return repo.save(room);
    }

    public Room updateStatus(int id, String status) {
        // Method body omitted, but assumed to exist for completeness
        return null;
    }

    /**
     * Assigns a room to a student based on capacity and availability checks.
     * This method contains the robust null checks to prevent the Whitelabel Error.
     */
    @Transactional
    public Room allotRoom(int roomId, int studentId) {
        // CRITICAL CHECK 1: Retrieve entities, handling potential non-existence.
        Room room = repo.findById(roomId).orElse(null);
        User student = userService.findUserById(studentId);

        // If room or student doesn't exist, exit immediately.
        if (room == null || student == null) {
            System.out.println("Allotment Failed: Room or Student not found.");
            return null;
        }

        // CRITICAL CHECK 2: Check capacity and role explicitly.
        if (room.getCurrentOccupancy() >= room.getCapacity()) {
            System.out.println("Allotment Failed: Room is full.");
            return null;
        }

        if (!"STUDENT".equals(student.getRole())) {
            System.out.println("Allotment Failed: Target user is not a student.");
            return null;
        }

        if (student.getAssignedRoom() != null) {
            System.out.println("Allotment Failed: Student is already assigned to a room.");
            return null;
        }

        // --- Assignment Logic ---

        // 1. Update Room Occupancy
        room.setCurrentOccupancy(room.getCurrentOccupancy() + 1);
        if (room.getCurrentOccupancy() == room.getCapacity()) {
            room.setAvailable(false);
        }
        repo.save(room);

        // 2. Link Student to Room
        student.setAssignedRoom(room);
        userService.save(student);

        return room;
    }
}