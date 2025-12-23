package com.example.pgaccomodation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.pgaccomodation.entity.PGPlace;
import com.example.pgaccomodation.service.OwnerService;

@RestController
@RequestMapping("/owner/places")
public class OwnerController {
	@Autowired
    private OwnerService ownerService;

    @PostMapping("/add")
    public PGPlace addPlace(@RequestBody PGPlace place) {
        return ownerService.addPGPlace(place);
    }
    @GetMapping
    public List<PGPlace> getAllPlaces() {
        return ownerService.getAllPlacesByOwner(null);
    }

    @GetMapping("/{ownerId}")
    public List<PGPlace> getPlacesByOwner(@PathVariable Long ownerId) {
        return ownerService.getAllPlacesByOwner(ownerId);
    }

    @PutMapping("/edit")
    public PGPlace editPlace(@RequestBody PGPlace place) {
        return ownerService.updatePlace(place);
    }

    @PutMapping("/{id}")
    public PGPlace changeStatus(@PathVariable Long id) {
        return ownerService.changeAvailability(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deletePlace(@PathVariable Long id) {
        ownerService.deletePlace(id);
    }
}
