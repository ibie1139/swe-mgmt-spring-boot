package com.manonexample;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * This acts as a DAO layer.
 *
 * JpaRepository:
 * Spring interface that gives you database operations for free without writing any code
 */
public interface SoftwareEngineerRepository extends JpaRepository<SoftwareEngineer, Integer> {
}
