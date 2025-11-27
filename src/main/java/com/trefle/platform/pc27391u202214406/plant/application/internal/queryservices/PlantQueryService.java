package com.trefle.platform.pc27391u202214406.plant.application.internal.queryservices;

import com.trefle.platform.pc27391u202214406.plant.domain.model.aggregates.Plant;
import com.trefle.platform.pc27391u202214406.plant.domain.model.queries.GetPlantsByFamilyQuery;
import com.trefle.platform.pc27391u202214406.plant.domain.model.repositories.PlantRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Application service for plant queries.
 */
public interface PlantQueryService {

    /**
     * Handles query to get plants by family.
     *
     * @param query query with family filter
     * @return list of plants that belong to the given family
     */
    List<Plant> handle(GetPlantsByFamilyQuery query);
}

/**
 * Implementation of plant query service.
 */
@Service
@Transactional
class PlantQueryServiceImpl implements PlantQueryService {

    private final PlantRepository plantRepository;

    public PlantQueryServiceImpl(PlantRepository plantRepository) {
        this.plantRepository = plantRepository;
    }

    @Override
    public List<Plant> handle(GetPlantsByFamilyQuery query) {
        return plantRepository.findByFamily(query.family());
    }
}
