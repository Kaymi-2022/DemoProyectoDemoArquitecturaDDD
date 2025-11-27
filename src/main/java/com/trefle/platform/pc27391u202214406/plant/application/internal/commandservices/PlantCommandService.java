package com.trefle.platform.pc27391u202214406.plant.application.internal.commandservices;

import com.trefle.platform.pc27391u202214406.plant.domain.model.aggregates.Plant;
import com.trefle.platform.pc27391u202214406.plant.domain.model.commands.CreatePlantCommand;
import com.trefle.platform.pc27391u202214406.plant.domain.model.repositories.PlantRepository;
import com.trefle.platform.pc27391u202214406.plant.domain.model.valueobjects.Status;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Application service for plant commands.
 * @author Alejandro
 */
public interface PlantCommandService {

    /**
     * Handles create plant command.
     *
     * @param command command with plant information
     * @return created plant
     */
    Plant handle(CreatePlantCommand command);
}

/**
 * Implementation of plant command service.
 * @author Alejandro
 */
@Service
@Transactional
class PlantCommandServiceImpl implements PlantCommandService {

    private final PlantRepository plantRepository;

    public PlantCommandServiceImpl(PlantRepository plantRepository) {
        this.plantRepository = plantRepository;
    }

    @Override
    public Plant handle(CreatePlantCommand command) {
        Optional<Plant> existingPlant =
                plantRepository.findByNameAndScientificNameAndFamilyAndAuthorAndStatus(
                        command.name(),
                        command.scientificName(),
                        command.family(),
                        command.author(),
                        Status.of(command.status())
                );

        if (existingPlant.isPresent()) {
            throw new IllegalArgumentException("Plant with same name, scientific name, family, author and status already exists.");
        }

        Plant plant = new Plant(
                command.name(),
                command.scientificName(),
                Status.of(command.status()),
                command.family(),
                command.author()
        );

        return plantRepository.save(plant);
    }
}
