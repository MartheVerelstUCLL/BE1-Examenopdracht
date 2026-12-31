package org.example.repository;


import org.example.model.Campus;
import org.example.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByCampus(Campus campus);
    boolean existsByNameAndCampus(String name, Campus campus);
}
