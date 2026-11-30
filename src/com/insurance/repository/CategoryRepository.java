package com.insurance.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.insurance.model.Category;


public class CategoryRepository {
	private final List<Category> categories = new ArrayList<>();
	
	// Create Category
	public void save(Category category) {
		categories.add(category);
		}
	
	//Retrieve all categories
	public List<Category> findAll(){
		return new ArrayList<>(categories);
	}
	
	// Find category by Id
	public Optional<Category> findById(int categoryId){
		return categories.stream()
				.filter(category->category.getCategoryId()== categoryId)
				.findFirst();
	}
	
	 // Find category by name
	public Optional<Category> findByName(String categoryName){
		return categories.stream()
				.filter(category->category.getCategoryName().equalsIgnoreCase(categoryName))
				.findFirst();
		
	}
	
	
    // Update category
	public boolean update(Category updateCategory) {
		for(int i=0;i<categories.size();i++) {
			if(categories.get(i).getCategoryId()==updateCategory.getCategoryId()) {
				categories.set(i, updateCategory);
				return true;
			}
		}
		return false;
	}
	
    // Delete category
	public boolean deleteById(int categoryId) {
		return categories.removeIf(category->category.getCategoryId()== categoryId);
		
	}
	

}
