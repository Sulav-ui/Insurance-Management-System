package com.insurance.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.insurance.model.SubCategory;

public class SubCategoryRepository {
	  private final List<SubCategory> subCategories = new ArrayList<>();

	    // Create
	    public void save(SubCategory subCategory) {
	        subCategories.add(subCategory);
	    }

	    // Retrieve all sub-categories
	    public List<SubCategory> findAll() {
	        return new ArrayList<>(subCategories);
	    }

	    // Find by sub-category ID
	    public Optional<SubCategory> findById(int subCategoryId) {
	        return subCategories.stream()
	                .filter(sub -> sub.getSubCategoryId() == subCategoryId)
	                .findFirst();
	    }

	    // Find all sub-categories belonging to a category
	    public List<SubCategory> findByCategoryId(int categoryId) {
	        return subCategories.stream()
	                .filter(sub -> sub.getCategoryId() == categoryId)
	                .collect(Collectors.toList());
	    }

	    // Update
	    public boolean update(SubCategory updatedSubCategory) {

	        for (int i = 0; i < subCategories.size(); i++) {

	            if (subCategories.get(i).getSubCategoryId()
	                    == updatedSubCategory.getSubCategoryId()) {

	                subCategories.set(i, updatedSubCategory);
	                return true;
	            }
	        }

	        return false;
	    }

	    // Delete
	    public boolean deleteById(int subCategoryId) {
	        return subCategories.removeIf(
	                sub -> sub.getSubCategoryId() == subCategoryId
	        );
	    }

}
