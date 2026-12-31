package org.example.service;

import org.example.model.Campus;
import org.example.model.Room;
import org.example.repository.CampusRepository;
import org.example.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepository;
    private final CampusRepository campusRepository;

    @Autowired
    public RoomService(RoomRepository roomRepository, CampusRepository campusRepository) {
        this.roomRepository = roomRepository;
        this.campusRepository = campusRepository;
    }

    public List<Room> allRooms() {
        return roomRepository.findAll();
    }

    public List<Room> getRoomsByCampus(String campusName) {
        Campus campus = findCampusOrThrow(campusName);
        return roomRepository.findByCampus(campus);
    }

    public Room getRoomById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Room niet gevonden"));
    }

    public Room createRoom(String campusName, Room room) {
        Campus campus = findCampusOrThrow(campusName);

        if (roomRepository.existsByNameAndCampus(room.getName(), campus)) {
            throw new IllegalArgumentException("Room " + room.getName() + " bestaat al op campus " + campus.getName());
        }
        room.setCampus(campus);
        return roomRepository.save(room);
    }

    public Room updateRoom(Long id, Room updatedRoom) {
        Room existing = getRoomById(id);

        if (!existing.getName().equalsIgnoreCase(updatedRoom.getName())
                && roomRepository.existsByNameAndCampus(updatedRoom.getName(), existing.getCampus())) {
            throw new IllegalArgumentException(
                    "Room " + updatedRoom.getName() + " bestaat al op campus " + existing.getCampus().getName()
            );
        }

        existing.setName(updatedRoom.getName());
        existing.setType(updatedRoom.getType());
        existing.setCapacity(updatedRoom.getCapacity());
        existing.setFirstNameLastName(updatedRoom.getFirstNameLastName());
        existing.setFloor(updatedRoom.getFloor());

        return roomRepository.save(existing);
    }

    public void deleteRoom(Long id) {
        Room existing = getRoomById(id);
        roomRepository.delete(existing);
    }

    private Campus findCampusOrThrow(String campusName) {
        return campusRepository.findByNameIgnoreCase(campusName)
                .orElseThrow(() -> new IllegalArgumentException("Campus niet gevonden"));
    }
}