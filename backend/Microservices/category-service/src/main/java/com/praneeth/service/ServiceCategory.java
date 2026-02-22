package com.praneeth.service;

import com.praneeth.dto.SalonDTO;
import com.praneeth.model.Category;

import java.util.Set;

public interface ServiceCategory {

    Category saveCategory(Category category, SalonDTO salonDTO);
    Set<Category> getAllCategoryBySalon(Long id);
    Category getCategoryById(Long id) throws Exception;
    void deleteCategoryById(Long id, Long salonId) throws Exception;
    Category findByIdAndSalonId(Long id, Long salonId) throws Exception;
}
