package com.example.pgaccomodation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.pgaccomodation.entity.Owner;
import com.example.pgaccomodation.entity.PGPlace;
import com.example.pgaccomodation.service.PGService;

@RestController
@RequestMapping("/pg")
public class PGController {
	@Autowired
    private PGService pgService;

    @GetMapping("/{city_id}")
    public List<PGPlace> getPGsByCity(@PathVariable("city_id")  String city) {
        return pgService.getPGsByCity(city);
    }

    @GetMapping("/{locality}")
    public List<PGPlace> getPGsByLocality(@PathVariable String locality) {
        return pgService.getPGsByLocality(locality);
    }

    @GetMapping("/details/{id}")
    public PGPlace getPGDetails(@PathVariable Long id) {
        return pgService.getPGDetails(id);
    }

    @GetMapping("/owner/{id}")
    public Owner getOwnerDetails(@PathVariable Long id) {
        return pgService.getOwnerDetails(id);
    }
}
