package com.example.pgaccomodation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.pgaccomodation.entity.Tenant;
import com.example.pgaccomodation.service.TenantService;

@RestController
@RequestMapping("/tenant")
public class TenantController {
	 @Autowired
	    private TenantService tenantService;

	    @PostMapping("/register")
	    public Tenant registerTenant(@RequestBody Tenant tenant) {
	        return tenantService.registerTenant(tenant);
	    }
}
