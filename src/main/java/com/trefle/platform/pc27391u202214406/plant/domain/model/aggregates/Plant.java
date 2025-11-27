package com.trefle.platform.pc27391u202214406.plant.domain.model.aggregates;

import com.trefle.platform.pc27391u202214406.plant.domain.model.valueobjects.Status;
import com.trefle.platform.pc27391u202214406.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;

/**
 * Planta represents a plant entity with its attributes.
 * @author Alejandro
 */
@Entity
public class Plant extends AuditableAbstractAggregateRoot {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String scientificName;

    @Embedded
    private Status status;

    @Column(nullable = false)
    private String family;

    @Column(nullable = false)
    private String author;

    protected Plant() {
        // for JPA
    }

    public Plant(String name,
                 String scientificName,
                 Status status,
                 String family,
                 String author) {

        this.name = name;
        this.scientificName = scientificName;
        this.status = status;
        this.family = family;
        this.author = author;
    }

    public String getName() {
        return name;
    }

    public String getScientificName() {
        return scientificName;
    }

    public Status getStatus() {
        return status;
    }

    public String getFamily() {
        return family;
    }

    public String getAuthor() {
        return author;
    }
}
