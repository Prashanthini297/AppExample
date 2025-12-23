package com.example.pgaccomodation.service;

import java.util.List;

import com.example.pgaccomodation.entity.Owner;
import com.example.pgaccomodation.entity.PGPlace;

public interface PGService {
	List<PGPlace> getPGsByCity(String city);

    List<PGPlace> getPGsByLocality(String locality);

    PGPlace getPGDetails(Long id);

    Owner getOwnerDetails(Long pgId);
}
