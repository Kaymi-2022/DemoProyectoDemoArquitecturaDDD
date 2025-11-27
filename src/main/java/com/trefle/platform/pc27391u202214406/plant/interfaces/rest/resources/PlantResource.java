package com.trefle.platform.pc27391u202214406.plant.interfaces.rest.resources;

import com.trefle.platform.pc27391u202214406.plant.domain.model.valueobjects.StatusType;

import java.time.LocalDateTime;

/**
 * Resource representing a plant with audit information.
 */
public record PlantResource(
        Long id,
        String name,
        String scientificName,
        StatusType status,
        String family,
        String author,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
