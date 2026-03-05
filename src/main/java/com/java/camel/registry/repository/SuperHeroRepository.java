package com.java.camel.registry.repository;

import com.java.camel.registry.entity.SuperHero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SuperHeroRepository extends JpaRepository<SuperHero, UUID> {
}
