package com.insurance.model;

import com.insurance.enums.CategoryStatus;

public class SubCategory {
	
	  	private int subCategoryId;
	    private int categoryId;
	    private String subCategoryName;
	    private String description;
	    private CategoryStatus status;
		public SubCategory(int subCategoryId, int categoryId, String subCategoryName, String description,
				CategoryStatus status) {
			super();
			this.subCategoryId = subCategoryId;
			this.categoryId = categoryId;
			this.subCategoryName = subCategoryName;
			this.description = description;
			this.status = status;
		}
		public int getSubCategoryId() {
			return subCategoryId;
		}
		public void setSubCategoryId(int subCategoryId) {
			this.subCategoryId = subCategoryId;
		}
		public int getCategoryId() {
			return categoryId;
		}
		public void setCategoryId(int categoryId) {
			this.categoryId = categoryId;
		}
		public String getSubCategoryName() {
			return subCategoryName;
		}
		public void setSubCategoryName(String subCategoryName) {
			this.subCategoryName = subCategoryName;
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
			return "SubCategory [subCategoryId=" + subCategoryId + ", categoryId=" + categoryId + ", subCategoryName="
					+ subCategoryName + ", description=" + description + ", status=" + status + "]";
		}
	    
		
	    

}
