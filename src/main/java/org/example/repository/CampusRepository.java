package org.example.repository;

import org.example.model.Campus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CampusRepository extends JpaRepository<Campus, String> {
    Optional<Campus> findByNameIgnoreCase(String name);

}
