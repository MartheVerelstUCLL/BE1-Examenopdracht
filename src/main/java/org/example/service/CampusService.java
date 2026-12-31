package org.example.service;

import org.example.model.Campus;
import org.example.repository.CampusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CampusService {

    private final CampusRepository campusRepository;

    @Autowired
    public CampusService(CampusRepository campusRepository) {
        this.campusRepository = campusRepository;
    }

    public List<Campus> allCampuses(){
        return campusRepository.findAll();
    }

    public Campus getCampusByName(String name) {
        return campusRepository.findByNameIgnoreCase(name)
                .orElseThrow(() -> new IllegalArgumentException("Campusnaam bestaat niet"));
    }

    public Campus createCampus (Campus campus) {
        if (campusRepository.existsById(campus.getName())) {
            throw new IllegalArgumentException("Campus met deze naam bestaat al" + campus.getName());
        }
        return campusRepository.save(campus);
    }

    public void deleteCampus(String name) {
        Campus existing = getCampusByName(name);
        campusRepository.delete(existing);
    }
}
