package com.example.pgaccomodation.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.pgaccomodation.entity.Tenant;
import com.example.pgaccomodation.repository.TenantRepository;
import com.example.pgaccomodation.service.TenantService;
@Service
public class TenantServiceImpl implements TenantService{
	@Autowired
    private TenantRepository tenantRepository;

    @Override
    public Tenant registerTenant(Tenant tenant) {
        if (tenant.getAge() < 18) {
            throw new RuntimeException("Tenant must be 18 years or older");
        }
        return tenantRepository.save(tenant);
    }
}
