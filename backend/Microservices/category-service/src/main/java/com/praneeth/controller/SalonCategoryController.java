package com.praneeth.controller;

import com.praneeth.dto.SalonDTO;
import com.praneeth.model.Category;
import com.praneeth.service.ServiceCategory;
import com.praneeth.service.client.SalonFeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categories/salon-owner")

public class SalonCategoryController {
    private final ServiceCategory serviceCategory;

    private final SalonFeignClient salonFeignClient;

    public SalonCategoryController(ServiceCategory serviceCategory, SalonFeignClient salonFeignClient) {
        this.serviceCategory = serviceCategory;
        this.salonFeignClient = salonFeignClient;
    }


    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody Category category,
                                                   @RequestHeader("Authorization") String jwt) throws Exception {

        SalonDTO salonDTO = salonFeignClient.getSalonByOwnerId(jwt).getBody();

        Category savedCategory = serviceCategory.saveCategory(category, salonDTO);
        return ResponseEntity.ok(savedCategory);
    }

    @GetMapping("/salon/{salonId}/category/{id}")
    public ResponseEntity<Category> getCategoriesByIdAndSalonId(@PathVariable Long id,@PathVariable Long salonId) throws Exception {
        Category category = serviceCategory.findByIdAndSalonId(id,salonId);
        return ResponseEntity.ok(category);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long id,
                                                 @RequestHeader("Authorization") String jwt) throws Exception {

        SalonDTO salonDTO = salonFeignClient.getSalonByOwnerId(jwt).getBody();
        serviceCategory.deleteCategoryById(id, salonDTO.getId());
        return ResponseEntity.ok("Category Deleted Successfully");
    }

}
