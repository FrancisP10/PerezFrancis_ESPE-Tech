package com.espe_tech_fp.persistence;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HardwareRepository
        extends JpaRepository<HardwareEntity, Long> {
}