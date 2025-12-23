package com.example.pgaccomodation.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.pgaccomodation.entity.PGPlace;
import com.example.pgaccomodation.repository.PGPlaceRepository;
import com.example.pgaccomodation.service.OwnerService;
@Service
public class OwnerServiceImpl implements OwnerService {
	@Autowired
    private PGPlaceRepository pgPlaceRepository;

    @Override
    public PGPlace addPGPlace(PGPlace place) {
        place.setAvailable(true);
        place.setVisitorCount(0);
        return pgPlaceRepository.save(place);
    }
    @Override
    public List<PGPlace> getAllPlaces() {
        return pgPlaceRepository.findAll();
    }

    @Override
    public List<PGPlace> getAllPlacesByOwner(Long ownerId) {
        return pgPlaceRepository.findAll()
                .stream()
                .filter(pg -> pg.getOwner() != null && pg.getOwner().getId().equals(ownerId))
                .toList();
    }

    @Override
    public PGPlace updatePlace(PGPlace place) {
        return pgPlaceRepository.save(place);
    }

    @Override
    public void deletePlace(Long placeId) {
        pgPlaceRepository.deleteById(placeId);
    }

    @Override
    public PGPlace changeAvailability(Long placeId) {
        PGPlace place = pgPlaceRepository.findById(placeId).orElse(null);
        if (place != null) {
            place.setAvailable(!place.isAvailable());
            return pgPlaceRepository.save(place);
        }
        return null;
    }

}
