package com.praneeth.controller;

import com.praneeth.model.Category;
import com.praneeth.service.ServiceCategory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/api/categories")

public class CategoryController {

    private final ServiceCategory serviceCategory;

    public CategoryController(ServiceCategory serviceCategory) {
        this.serviceCategory = serviceCategory;
    }


    @GetMapping("/salon/{id}")
    public ResponseEntity<Set<Category>> getCategoriesBySalon(@PathVariable Long id){
        Set<Category> categories = serviceCategory.getAllCategoryBySalon(id);
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) throws Exception {
        Category category = serviceCategory.getCategoryById(id);
        return ResponseEntity.ok(category);
    }

}
