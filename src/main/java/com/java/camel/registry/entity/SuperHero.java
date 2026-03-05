package com.java.camel.registry.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity
@Table(name = "super_hero")
public class SuperHero implements Serializable {
    private static final long serialVersionUID = -7529266820643998609L;

    @Id
    private UUID id;

    private String name;
    private String descriptor;
    private String power;
    private String prefix;
    private String suffix;
    private LocalDateTime foundAt;
}
