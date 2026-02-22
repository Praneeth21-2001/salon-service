package com.praneeth.service.impl;

import com.praneeth.dto.SalonDTO;
import com.praneeth.model.Category;
import com.praneeth.repository.CategoryRepository;
import com.praneeth.service.ServiceCategory;
import org.springframework.stereotype.Service;

import java.util.Set;
@Service

public class CategoryServiceImpl implements ServiceCategory {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category saveCategory(Category category, SalonDTO salonDTO) {
        Category newCategory = new Category();
        newCategory.setName(category.getName());
        newCategory.setImage(category.getImage());
        newCategory.setSalonId(salonDTO.getId());

        return categoryRepository.save(newCategory);
    }

    @Override
    public Set<Category> getAllCategoryBySalon(Long id) {
        return categoryRepository.findBySalonId(id);
    }

    @Override
    public Category getCategoryById(Long id) throws Exception {
        Category category = categoryRepository.findById(id).orElse(null);

        if (category==null){
            throw new Exception("Category not exist with this id"+id);
        }
        return category;
    }

    @Override
    public void deleteCategoryById(Long id, Long salonId) throws Exception {

        Category category = getCategoryById(id);

        if(!category.getSalonId().equals(salonId)){
            throw new Exception("You don't have permission to delete this category");

        }
        categoryRepository.deleteById(id);

    }

    @Override
    public Category findByIdAndSalonId(Long id, Long salonId) throws Exception {
        Category category= categoryRepository.findByIdAndSalonId(id,salonId);
        if (category==null){
            throw new Exception("Category Not Found.");
        }
        return category;
    }
}
