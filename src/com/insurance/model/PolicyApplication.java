package com.insurance.model;

import java.time.LocalDate;

import com.insurance.enums.ApplicationStatus;

public class PolicyApplication {

	 	private int applicationId;
	    private int userId;
	    private int policyId;
	    private LocalDate applicationDate;
	    private ApplicationStatus status;
		public PolicyApplication(int applicationId, int userId, int policyId, LocalDate applicationDate,
				ApplicationStatus status) {
			super();
			this.applicationId = applicationId;
			this.userId = userId;
			this.policyId = policyId;
			this.applicationDate = applicationDate;
			this.status = status;
		}
	    
		public PolicyApplication() {
		}

		public int getApplicationId() {
			return applicationId;
		}

		public void setApplicationId(int applicationId) {
			this.applicationId = applicationId;
		}

		public int getUserId() {
			return userId;
		}

		public void setUserId(int userId) {
			this.userId = userId;
		}

		public int getPolicyId() {
			return policyId;
		}

		public void setPolicyId(int policyId) {
			this.policyId = policyId;
		}

		public LocalDate getApplicationDate() {
			return applicationDate;
		}

		public void setApplicationDate(LocalDate applicationDate) {
			this.applicationDate = applicationDate;
		}

		public ApplicationStatus getStatus() {
			return status;
		}

		public void setStatus(ApplicationStatus status) {
			this.status = status;
		}

		@Override
		public String toString() {
			return "PolicyApplication [applicationId=" + applicationId + ", userId=" + userId + ", policyId=" + policyId
					+ ", applicationDate=" + applicationDate + ", status=" + status + "]";
		}
		
		
}
