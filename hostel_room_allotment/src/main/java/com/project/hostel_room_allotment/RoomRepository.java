package com.project.hostel_room_allotment;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Integer> {
    long countByIsAvailable(boolean isAvailable);

    /** NEW: Method to fetch room by its unique number. **/
    Room findByRoomNumber(String roomNumber);
}