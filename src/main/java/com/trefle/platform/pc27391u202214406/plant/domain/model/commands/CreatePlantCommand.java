package com.trefle.platform.pc27391u202214406.plant.domain.model.commands;

import com.trefle.platform.pc27391u202214406.plant.domain.model.valueobjects.StatusType;

/**
 * Command to create a new Plant.
 * @author Alejandro
 */
public record CreatePlantCommand(
        String name,
        String scientificName,
        StatusType status,
        String family,
        String author
) {
}
