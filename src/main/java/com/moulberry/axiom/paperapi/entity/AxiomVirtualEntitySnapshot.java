package com.moulberry.axiom.paperapi.entity;

import java.util.Objects;
import java.util.UUID;

public record AxiomVirtualEntitySnapshot(
        String entityTypeKey,
        UUID worldUuid,
        double x,
        double y,
        double z,
        float yaw,
        float pitch,
        AxiomNbtCompound entityData
) {
    public AxiomVirtualEntitySnapshot {
        Objects.requireNonNull(entityTypeKey, "entityTypeKey");
        Objects.requireNonNull(worldUuid, "worldUuid");
        Objects.requireNonNull(entityData, "entityData");
        if (entityTypeKey.isBlank()) {
            throw new IllegalArgumentException("entityTypeKey must not be blank");
        }
    }
}
