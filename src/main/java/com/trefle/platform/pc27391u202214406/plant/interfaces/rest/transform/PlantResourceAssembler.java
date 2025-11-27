package com.trefle.platform.pc27391u202214406.plant.interfaces.rest.transform;

import com.trefle.platform.pc27391u202214406.plant.domain.model.aggregates.Plant;
import com.trefle.platform.pc27391u202214406.plant.domain.model.commands.CreatePlantCommand;
import com.trefle.platform.pc27391u202214406.plant.interfaces.rest.resources.CreatePlantResource;
import com.trefle.platform.pc27391u202214406.plant.interfaces.rest.resources.PlantResource;


public class PlantResourceAssembler {

    private PlantResourceAssembler() {
        // utility class
    }

    /**
     * Builds a CreatePlantCommand from CreatePlantResource.
     *
     * @param resource create plant resource
     * @return create plant command
     */
    public static CreatePlantCommand toCommandFromResource(CreatePlantResource resource) {
        return new CreatePlantCommand(
                resource.name(),
                resource.scientificName(),
                resource.status(),
                resource.family(),
                resource.author()
        );
    }

    /**
     * Builds a PlantResource from Plant aggregate.
     *
     * @param plant plant aggregate
     * @return plant resource
     */
    public static PlantResource toResourceFromEntity(Plant plant) {
        return new PlantResource(
                plant.getId(),
                plant.getName(),
                plant.getScientificName(),
                plant.getStatus().getValue(),
                plant.getFamily(),
                plant.getAuthor(),
                plant.getCreatedAt(),
                plant.getUpdatedAt()
        );
    }
}
