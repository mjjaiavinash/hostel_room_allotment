package com.project.hostel_room_allotment;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class MaintenanceRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String issueDescription;
    private String roomNumber;
    private String status = "PENDING";
    private LocalDateTime createdDate = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "student_id") // This FK requires student_id to exist
    private User student;

    public MaintenanceRequest() {}

    // --- Getters & Setters --- (Must be correct in your file)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getIssueDescription() { return issueDescription; }
    public void setIssueDescription(String issueDescription) { this.issueDescription = issueDescription; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
    public User getStudent() { return student; }
    public void setStudent(User student) { this.student = student; }
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
}