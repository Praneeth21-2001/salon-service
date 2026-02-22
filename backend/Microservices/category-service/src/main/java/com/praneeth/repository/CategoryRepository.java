package com.praneeth.repository;

import com.praneeth.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;

public interface CategoryRepository extends JpaRepository<Category,Long> {

    Set<Category> findBySalonId(Long salod);
    Category findByIdAndSalonId(Long id, Long salonId);

}
