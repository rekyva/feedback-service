package com.feedback.feedback.entity;

import com.feedback.feedback.listener.AuditListener;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditListener.class)
public class AuditableEntity {

    private Instant createdAt;
}
