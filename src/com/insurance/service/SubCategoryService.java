package com.insurance.service;

import java.util.List;

import com.insurance.enums.CategoryStatus;
import com.insurance.enums.Role;
import com.insurance.enums.UserStatus;

import com.insurance.model.Category;
import com.insurance.model.SubCategory;
import com.insurance.model.User;

import com.insurance.repository.CategoryRepository;
import com.insurance.repository.SubCategoryRepository;
import com.insurance.repository.PolicyRepository;

import com.insurance.exception.ResourceNotFoundException;
import com.insurance.exception.DuplicateResourceException;
import com.insurance.exception.UnauthorizedAccessException;
import com.insurance.exception.BusinessException;

import com.insurance.util.IdGenerator;
import com.insurance.util.ValidationUtil;

public class SubCategoryService {

    private final CategoryRepository categoryRepository;
    private final SubCategoryRepository subCategoryRepository;
    private final PolicyRepository policyRepository;

    // Constructor-based dependency injection
    public SubCategoryService(
            CategoryRepository categoryRepository,
            SubCategoryRepository subCategoryRepository,
            PolicyRepository policyRepository) {

        this.categoryRepository = categoryRepository;
        this.subCategoryRepository = subCategoryRepository;
        this.policyRepository = policyRepository;
    }

    // ==========================================
    // ADD SUB-CATEGORY
    // ==========================================

    public SubCategory addSubCategory(
            User admin,
            int categoryId,
            String subCategoryName,
            String description) {

        validateAdmin(admin);

        validateCategory(categoryId);

        ValidationUtil.validateRequired(
                subCategoryName, "Sub-category name");

        validateDuplicate(
                categoryId, subCategoryName, -1);

        SubCategory subCategory = new SubCategory(
                IdGenerator.generateSubCategoryId(),
                categoryId,
                subCategoryName.trim(),
                description,
                CategoryStatus.ACTIVE
        );

        subCategoryRepository.save(subCategory);

        return subCategory;
    }

    // ==========================================
    // VIEW ALL SUB-CATEGORIES - ADMIN
    // ==========================================

    public List<SubCategory> getAllSubCategories(
            User admin) {

        validateAdmin(admin);

        return subCategoryRepository.findAll();
    }

    // ==========================================
    // VIEW ACTIVE SUB-CATEGORIES - CUSTOMER
    // ==========================================

    public List<SubCategory> getActiveSubCategories(
            int categoryId) {

        validateCategory(categoryId);

        return subCategoryRepository
                .findByCategoryId(categoryId)
                .stream()
                .filter(subCategory ->
                        subCategory.getStatus()
                                == CategoryStatus.ACTIVE)
                .toList();
    }

    // ==========================================
    // GET SUB-CATEGORY BY ID
    // ==========================================

    public SubCategory getSubCategoryById(
            int subCategoryId) {

        ValidationUtil.validatePositiveNumber(
                subCategoryId, "Sub-category ID");

        return subCategoryRepository
                .findById(subCategoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Sub-category not found"));
    }

    // ==========================================
    // UPDATE SUB-CATEGORY
    // ==========================================

    public SubCategory updateSubCategory(
            User admin,
            int subCategoryId,
            int categoryId,
            String subCategoryName,
            String description,
            CategoryStatus status) {

        validateAdmin(admin);

        getSubCategoryById(subCategoryId);

        validateCategory(categoryId);

        ValidationUtil.validateRequired(
                subCategoryName, "Sub-category name");

        ValidationUtil.validateNotNull(
                status, "Sub-category status");

        validateDuplicate(
                categoryId,
                subCategoryName,
                subCategoryId
        );

        SubCategory updatedSubCategory = new SubCategory(
                subCategoryId,
                categoryId,
                subCategoryName.trim(),
                description,
                status
        );

        subCategoryRepository.update(updatedSubCategory);

        return updatedSubCategory;
    }

    // ==========================================
    // DELETE SUB-CATEGORY
    // ==========================================

    public void deleteSubCategory(
            User admin, int subCategoryId) {

        validateAdmin(admin);

        getSubCategoryById(subCategoryId);

        if (!policyRepository
                .findBySubCategoryId(subCategoryId)
                .isEmpty()) {

            throw new BusinessException(
                    "Cannot delete sub-category containing policies");
        }

        subCategoryRepository.deleteById(subCategoryId);
    }

    // ==========================================
    // VALIDATE PARENT CATEGORY
    // ==========================================

    private void validateCategory(int categoryId) {

        ValidationUtil.validatePositiveNumber(
                categoryId, "Category ID");

        Category category = categoryRepository
                .findById(categoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Parent category not found"));

        if (category.getStatus() != CategoryStatus.ACTIVE) {

            throw new BusinessException(
                    "Parent category is inactive");
        }
    }

    // ==========================================
    // VALIDATE DUPLICATE SUB-CATEGORY
    // ==========================================

    private void validateDuplicate(
            int categoryId,
            String subCategoryName,
            int excludedId) {

        boolean duplicate = subCategoryRepository
                .findByCategoryId(categoryId)
                .stream()
                .anyMatch(subCategory ->
                        subCategory.getSubCategoryName()
                                .equalsIgnoreCase(
                                        subCategoryName.trim())
                        && subCategory.getSubCategoryId()
                                != excludedId);

        if (duplicate) {

            throw new DuplicateResourceException(
                    "Sub-category already exists in this category");
        }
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