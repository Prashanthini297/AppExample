package com.example.pgaccomodation.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.example.pgaccomodation.entity.PGPlace;
public interface  PGPlaceRepository extends JpaRepository<PGPlace, Long> {

    List<PGPlace> findByCityAndAvailableTrue(String city);

    List<PGPlace> findByLocalityContainingIgnoreCaseAndAvailableTrue(String locality);
}
