package com.project.hostel_room_allotment;

import jakarta.persistence.*;

@Entity
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String roomNumber;
    private String type;
    private int capacity; // NEW: Total capacity
    private int currentOccupancy = 0; // NEW: Current occupants
    private boolean isAvailable = true;

    @ManyToOne
    private User assignedStudent; // Simple one-student link

    public Room() {}

    // Getters & Setters (including new capacity/occupancy fields)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public int getCurrentOccupancy() { return currentOccupancy; }
    public void setCurrentOccupancy(int currentOccupancy) { this.currentOccupancy = currentOccupancy; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
    public User getAssignedStudent() { return assignedStudent; }
    public void setAssignedStudent(User assignedStudent) { this.assignedStudent = assignedStudent; }
}