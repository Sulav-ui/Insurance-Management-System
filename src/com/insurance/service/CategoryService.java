package com.insurance.service;

import java.util.List;

import com.insurance.enums.CategoryStatus;
import com.insurance.enums.Role;
import com.insurance.enums.UserStatus;

import com.insurance.model.Category;
import com.insurance.model.User;

import com.insurance.repository.CategoryRepository;
import com.insurance.repository.SubCategoryRepository;

import com.insurance.exception.ResourceNotFoundException;
import com.insurance.exception.DuplicateResourceException;
import com.insurance.exception.UnauthorizedAccessException;
import com.insurance.exception.BusinessException;

import com.insurance.util.IdGenerator;
import com.insurance.util.ValidationUtil;

public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final SubCategoryRepository subCategoryRepository;

    // Constructor-based dependency injection
    public CategoryService(
            CategoryRepository categoryRepository,
            SubCategoryRepository subCategoryRepository) {

        this.categoryRepository = categoryRepository;
        this.subCategoryRepository = subCategoryRepository;
    }

    // ==========================================
    // ADD CATEGORY
    // ==========================================

    public Category addCategory(
            User admin,
            String categoryName,
            String description) {

        validateAdmin(admin);

        ValidationUtil.validateRequired(
                categoryName, "Category name");

        if (categoryRepository
                .findByName(categoryName.trim())
                .isPresent()) {

            throw new DuplicateResourceException(
                    "Category already exists");
        }

        Category category = new Category(
                IdGenerator.generateCategoryId(),
                categoryName.trim(),
                description,
                CategoryStatus.ACTIVE
        );

        categoryRepository.save(category);

        return category;
    }

    // ==========================================
    // VIEW ALL CATEGORIES - ADMIN
    // ==========================================

    public List<Category> getAllCategories(User admin) {

        validateAdmin(admin);

        return categoryRepository.findAll();
    }

    // ==========================================
    // VIEW ACTIVE CATEGORIES - CUSTOMER
    // ==========================================

    public List<Category> getActiveCategories() {

        return categoryRepository.findAll()
                .stream()
                .filter(category ->
                        category.getStatus()
                                == CategoryStatus.ACTIVE)
                .toList();
    }

    // ==========================================
    // GET CATEGORY BY ID
    // ==========================================

    public Category getCategoryById(int categoryId) {

        ValidationUtil.validatePositiveNumber(
                categoryId, "Category ID");

        return categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found"));
    }

    // ==========================================
    // UPDATE CATEGORY
    // ==========================================

    public Category updateCategory(
            User admin,
            int categoryId,
            String categoryName,
            String description,
            CategoryStatus status) {

        validateAdmin(admin);

        ValidationUtil.validateRequired(
                categoryName, "Category name");

        ValidationUtil.validateNotNull(
                status, "Category status");

        getCategoryById(categoryId);

        boolean duplicate = categoryRepository.findAll()
                .stream()
                .anyMatch(category ->
                        category.getCategoryName()
                                .equalsIgnoreCase(
                                        categoryName.trim())
                        && category.getCategoryId()
                                != categoryId);

        if (duplicate) {

            throw new DuplicateResourceException(
                    "Category name already exists");
        }

        Category updatedCategory = new Category(
                categoryId,
                categoryName.trim(),
                description,
                status
        );

        categoryRepository.update(updatedCategory);

        return updatedCategory;
    }

    // ==========================================
    // DELETE CATEGORY
    // ==========================================

    public void deleteCategory(
            User admin, int categoryId) {

        validateAdmin(admin);

        getCategoryById(categoryId);

        if (!subCategoryRepository
                .findByCategoryId(categoryId)
                .isEmpty()) {

            throw new BusinessException(
                    "Cannot delete category containing sub-categories");
        }

        categoryRepository.deleteById(categoryId);
    }

    // ==========================================
    // ADMIN AUTHORIZATION
    // ==========================================

    private void validateAdmin(User admin) {

        if (admin == null
                || admin.getRole() != Role.ADMIN
                || admin.getStatus() != UserStatus.ACTIVE) {

            throw new UnauthorizedAccessException(
                    "Access denied. Admin privileges required");
        }
    }
}