package com.insurance.model;

import com.insurance.enums.CategoryStatus;

public class Category {
	  	private int categoryId;
	    private String categoryName;
	    private String description;
	    private CategoryStatus status;
		public Category(int categoryId, String categoryName, String description, CategoryStatus status) {
			super();
			this.categoryId = categoryId;
			this.categoryName = categoryName;
			this.description = description;
			this.status = status;
		}
		public int getCategoryId() {
			return categoryId;
		}
		public void setCategoryId(int categoryId) {
			this.categoryId = categoryId;
		}
		public String getCategoryName() {
			return categoryName;
		}
		public void setCategoryName(String categoryName) {
			this.categoryName = categoryName;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public CategoryStatus getStatus() {
			return status;
		}
		public void setStatus(CategoryStatus status) {
			this.status = status;
		}
		@Override
		public String toString() {
			return "Category [categoryId=" + categoryId + ", categoryName=" + categoryName + ", description="
					+ description + ", status=" + status + "]";
		}
		
}
