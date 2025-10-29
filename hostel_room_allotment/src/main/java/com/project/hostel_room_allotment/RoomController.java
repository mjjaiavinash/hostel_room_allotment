package com.project.hostel_room_allotment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;

@RestController // Handles REST APIs, returning JSON/data
@RequestMapping("/rooms")
@CrossOrigin(origins = "*")
public class RoomController {

    @Autowired
    private RoomService service;

    /**
     * API Endpoint: GET /rooms/api/all
     * Fetches all rooms (used when populating external data grids, or for debugging).
     * This unique path avoids conflict with AdminController's GET /rooms page.
     */
    @GetMapping("/api/all")
    public List<Room> getAllRooms() {
        return service.getAllRooms();
    }

    /**
     * API Endpoint: POST /rooms
     * Adds a new room (used by Admin UI if a dedicated form is used).
     */
    @PostMapping
    public Room addRoom(@RequestBody Room room) {
        return service.addRoom(room);
    }

    /**
     * API Endpoint: PUT /rooms/allot/{roomId}
     * Core logic for assigning a student to a room.
     * Note: This is called via POST from the HTML form (using the hidden _method=put field).
     */
    @PutMapping("/allot/{roomId}")
    public ResponseEntity<Room> allotRoom(@PathVariable int roomId, @RequestParam int studentId) {

        Room updatedRoom = service.allotRoom(roomId, studentId);

        if (updatedRoom != null) {
            // Success: Returns 200 OK with the updated room data
            return ResponseEntity.ok(updatedRoom);
        } else {
            // Failure: Returns 400 Bad Request (room full or student already assigned)
            return ResponseEntity.badRequest().build();
        }
    }
}