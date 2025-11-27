package com.trefle.platform.pc27391u202214406.plant.interfaces.rest;

import com.trefle.platform.pc27391u202214406.plant.application.internal.commandservices.PlantCommandService;
import com.trefle.platform.pc27391u202214406.plant.application.internal.queryservices.PlantQueryService;
import com.trefle.platform.pc27391u202214406.plant.domain.model.commands.CreatePlantCommand;
import com.trefle.platform.pc27391u202214406.plant.domain.model.queries.GetPlantsByFamilyQuery;
import com.trefle.platform.pc27391u202214406.plant.domain.model.aggregates.Plant;
import com.trefle.platform.pc27391u202214406.plant.interfaces.rest.resources.CreatePlantResource;
import com.trefle.platform.pc27391u202214406.plant.interfaces.rest.resources.PlantResource;
import com.trefle.platform.pc27391u202214406.plant.interfaces.rest.transform.PlantResourceAssembler;
import com.trefle.platform.pc27391u202214406.plant.domain.model.valueobjects.StatusType;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
 * @author Alejandro
 */

@RestController
@RequestMapping("/api/v1/plants")
public class PlantController {

    private final PlantCommandService plantCommandService;
    private final PlantQueryService plantQueryService;

    public PlantController(PlantCommandService plantCommandService,
                           PlantQueryService plantQueryService) {
        this.plantCommandService = plantCommandService;
        this.plantQueryService = plantQueryService;
    }

    /**
     * Creates a new plant.
     *
     * @param resource resource with plant data
     * @return created plant resource
     */
    @PostMapping
    public ResponseEntity<?> createPlant(@Valid @RequestBody CreatePlantResource resource) {
        try {
            CreatePlantCommand command = PlantResourceAssembler.toCommandFromResource(resource);

            Plant plant = plantCommandService.handle(command);

            PlantResource plantResource = PlantResourceAssembler.toResourceFromEntity(plant);

            return new ResponseEntity<>(plantResource, HttpStatus.CREATED);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Unexpected error while creating plant.");
        }
    }

    /**
     * Gets plants by family.
     *
     * @param family family name
     * @return list of plant resources
     */
    @GetMapping
    public ResponseEntity<?> getPlantsByFamily(@RequestParam("family") String family) {
        GetPlantsByFamilyQuery query = new GetPlantsByFamilyQuery(family);

        List<Plant> plants = plantQueryService.handle(query);

        if (plants.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Plants not found for given family.");
        }

        List<PlantResource> resources = plants.stream()
                .map(PlantResourceAssembler::toResourceFromEntity)
                .toList();

        return ResponseEntity.ok(resources);
    }
}
