package com.example.pgaccomodation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.pgaccomodation.entity.Tenant;

public interface TenantRepository extends JpaRepository<Tenant, Long> {
}

