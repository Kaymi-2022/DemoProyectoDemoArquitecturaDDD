package com.trefle.platform.pc27391u202214406.plant.domain.model.repositories;

import com.trefle.platform.pc27391u202214406.plant.domain.model.aggregates.Plant;
import com.trefle.platform.pc27391u202214406.plant.domain.model.valueobjects.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Plant repository for persistence operations.
 */
public interface PlantRepository extends JpaRepository<Plant, Long> {

    List<Plant> findByFamily(String family);

    Optional<Plant> findByNameAndScientificNameAndFamilyAndAuthorAndStatus(
            String name,
            String scientificName,
            String family,
            String author,
            Status status
    );
}
