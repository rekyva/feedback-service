package com.feedback.feedback.listener;

import com.feedback.feedback.entity.AuditableEntity;
import jakarta.persistence.PrePersist;

import java.time.Instant;

public class AuditListener {

    @PrePersist
    public void prePersist(AuditableEntity entity) {
        entity.setCreatedAt(Instant.now());
    }

}
