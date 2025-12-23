package com.example.pgaccomodation.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.pgaccomodation.entity.Owner;
import com.example.pgaccomodation.entity.PGPlace;
import com.example.pgaccomodation.repository.PGPlaceRepository;
import com.example.pgaccomodation.service.PGService;
@Service
public class PGServiceImpl implements PGService{
	@Autowired
    private PGPlaceRepository pgRepo;

    @Override
    public List<PGPlace> getPGsByCity(String city) {
        return pgRepo.findByCityAndAvailableTrue(city);
    }

    @Override
    public List<PGPlace> getPGsByLocality(String locality) {
        return pgRepo.findByLocalityContainingIgnoreCaseAndAvailableTrue(locality);
    }

    @Override
    public PGPlace getPGDetails(Long id) {
        return pgRepo.findById(id).orElse(null);
    }

    @Override
    public Owner getOwnerDetails(Long pgId) {
        PGPlace pg = getPGDetails(pgId);
        return pg.isAvailable() ? pg.getOwner() : null;
}}
