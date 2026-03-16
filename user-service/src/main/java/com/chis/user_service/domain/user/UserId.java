package com.chis.user_service.domain.user;

import org.jmolecules.ddd.annotation.ValueObject;

import java.util.UUID;

@ValueObject
public record UserId(UUID value) {

    public UserId {
        if (value == null) throw new IllegalArgumentException("ID cannot be null");
    }

    public static UserId of(UUID value) {
        return new UserId(value);
    }

    public static UserId create() {
        return new UserId(UUID.randomUUID());
    }

    @Override
    public String toString() {
        return "UserId{" + "value=" + value + '}';
    }
}
