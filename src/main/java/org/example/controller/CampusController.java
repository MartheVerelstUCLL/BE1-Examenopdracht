package org.example.controller;

import jakarta.validation.Valid;
import org.example.model.Campus;
import org.example.service.CampusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/campus")
public class CampusController {
    private final CampusService campusService;

    @Autowired
    public CampusController(CampusService campusService) {
        this.campusService = campusService;
    }

    @GetMapping
    public Object allCampuses(@RequestParam(value = "name", required = false) String name) {
        if (name == null) {
            return campusService.allCampuses();
        }
        return campusService.getCampusByName(name);
    }

    @GetMapping("/{name}")
    public Campus getCampusByName(@PathVariable String name) {
        return campusService.getCampusByName(name);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Campus createCampus(@Valid @RequestBody Campus campus) {
        return campusService.createCampus(campus);
    }

    @DeleteMapping("/{name}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCampus(@PathVariable String name) {
        campusService.deleteCampus(name);
    }
}
