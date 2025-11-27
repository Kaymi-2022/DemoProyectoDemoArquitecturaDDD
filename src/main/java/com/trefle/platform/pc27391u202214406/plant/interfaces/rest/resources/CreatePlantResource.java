package com.trefle.platform.pc27391u202214406.plant.interfaces.rest.resources;

import com.trefle.platform.pc27391u202214406.plant.domain.model.valueobjects.StatusType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Resource used to create a plant.
 */
public record CreatePlantResource(
        @NotBlank(message = "Name is required.")
        String name,

        @NotBlank(message = "Scientific name is required.")
        String scientificName,

        @NotNull(message = "Status is required.")
        StatusType status,

        @NotBlank(message = "Family is required.")
        String family,

        @NotBlank(message = "Author is required.")
        String author
) {
}
