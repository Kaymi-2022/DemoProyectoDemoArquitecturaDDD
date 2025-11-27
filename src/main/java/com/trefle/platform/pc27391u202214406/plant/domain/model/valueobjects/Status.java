package com.trefle.platform.pc27391u202214406.plant.domain.model.valueobjects;

import jakarta.persistence.*;

/**
 * Valor que encapsula el estado de la planta.
 * @author Alejandro
 */
@Embeddable
public class Status {

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private StatusType value;

    protected Status() {
        // for JPA
    }

    private Status(StatusType value) {
        this.value = value;
    }

    public static Status of(StatusType value) {
        return new Status(value);
    }

    public StatusType getValue() {
        return value;
    }

    // value object equality
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Status)) return false;
        Status other = (Status) o;
        return value == other.value;
    }

    @Override
    public int hashCode() {
        return value != null ? value.hashCode() : 0;
    }
}
