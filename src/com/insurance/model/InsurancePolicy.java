package com.insurance.model;

import java.math.BigDecimal;

import com.insurance.enums.PolicyStatus;

public class InsurancePolicy {
    private int policyId;
    private int subCategoryId;
    private String policyName;
    private String description;
    private BigDecimal premium;
    private BigDecimal coverageAmount;
    private int duration;
    private PolicyStatus status;
    
	public InsurancePolicy(int policyId, int subCategoryId, String policyName, String description, BigDecimal premium,
			BigDecimal coverageAmount, int duration, PolicyStatus status) {
		super();
		this.policyId = policyId;
		this.subCategoryId = subCategoryId;
		this.policyName = policyName;
		this.description = description;
		this.premium = premium;
		this.coverageAmount = coverageAmount;
		this.duration = duration;
		this.status = status;
	}
	
	public InsurancePolicy() {
	}
	
	public int getPolicyId() {
		return policyId;
	}
	public void setPolicyId(int policyId) {
		this.policyId = policyId;
	}
	public int getSubCategoryId() {
		return subCategoryId;
	}
	public void setSubCategoryId(int subCategoryId) {
		this.subCategoryId = subCategoryId;
	}
	public String getPolicyName() {
		return policyName;
	}
	public void setPolicyName(String policyName) {
		this.policyName = policyName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public BigDecimal getPremium() {
		return premium;
	}
	public void setPremium(BigDecimal premium) {
		this.premium = premium;
	}
	public BigDecimal getCoverageAmount() {
		return coverageAmount;
	}
	public void setCoverageAmount(BigDecimal coverageAmount) {
		this.coverageAmount = coverageAmount;
	}
	public int getDuration() {
		return duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	public PolicyStatus getStatus() {
		return status;
	}
	public void setStatus(PolicyStatus status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "InsurancePolicy [policyId=" + policyId + ", subCategoryId=" + subCategoryId + ", policyName="
				+ policyName + ", description=" + description + ", premium=" + premium + ", coverageAmount="
				+ coverageAmount + ", duration=" + duration + ", status=" + status + "]";
	}
    
    

}
