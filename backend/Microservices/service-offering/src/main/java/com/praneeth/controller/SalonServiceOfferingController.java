package com.praneeth.controller;

import com.praneeth.dto.CategoryDTO;
import com.praneeth.dto.SalonDTO;
import com.praneeth.dto.ServiceDTO;
import com.praneeth.model.ServiceOffering;
import com.praneeth.service.ServiceOfferingService;
import com.praneeth.service.client.CategoryFeignClient;
import com.praneeth.service.client.SalonFeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/service-offering/salon-owner")
public class SalonServiceOfferingController {

    private final ServiceOfferingService serviceOfferingService;
    private final SalonFeignClient salonFeignClient;
    private final CategoryFeignClient categoryFeignClient;

    public SalonServiceOfferingController(ServiceOfferingService serviceOfferingService, SalonFeignClient salonFeignClient, CategoryFeignClient categoryFeignClient) {
        this.serviceOfferingService = serviceOfferingService;
        this.salonFeignClient = salonFeignClient;
        this.categoryFeignClient = categoryFeignClient;
    }

    @PostMapping
    public ResponseEntity<ServiceOffering> createService(@RequestBody ServiceDTO serviceDTO,@RequestHeader("Authorization") String jwt) throws Exception {

        SalonDTO salonDTO = salonFeignClient.getSalonByOwnerId(jwt).getBody();


        CategoryDTO categoryDTO = categoryFeignClient.getCategoriesByIdandSalonId(serviceDTO.getCategory(),salonDTO.getId()).getBody();


        ServiceOffering serviceOfferings = serviceOfferingService.createService(salonDTO,serviceDTO,categoryDTO);

        return ResponseEntity.ok(serviceOfferings);
    }

    @PostMapping("/{id}")
    public ResponseEntity<ServiceOffering> updateService(@PathVariable Long id, @RequestBody ServiceOffering serviceOffering) throws Exception {

        ServiceOffering serviceOfferings = serviceOfferingService.updateService(id,serviceOffering);

        return ResponseEntity.ok(serviceOfferings);
    }
}
