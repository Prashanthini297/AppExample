package com.example.pgaccomodation.service;

import java.util.List;

import com.example.pgaccomodation.entity.PGPlace;

public interface OwnerService {
	 PGPlace addPGPlace(PGPlace place);
	 List<PGPlace> getAllPlaces();


	    List<PGPlace> getAllPlacesByOwner(Long ownerId);

	    PGPlace updatePlace(PGPlace place);

	    void deletePlace(Long placeId);

	    PGPlace changeAvailability(Long placeId);
}
