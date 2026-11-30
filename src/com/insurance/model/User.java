package com.insurance.model;

import com.insurance.enums.Role;
import com.insurance.enums.UserStatus;

public class User {
	 	private int userId;
	    private String name;
	    private String email;
	    private String phone;
	    private String username;
	    private String password;
	    private Role role;
	    private UserStatus status;
		public User(int userId, String name, String email, String phone, String username, String password, Role role,
				UserStatus status) {
			
			this.userId = userId;
			this.name = name;
			this.email = email;
			this.phone = phone;
			this.username = username;
			this.password = password;
			this.role = role;
			this.status = status;
		}
		
		public User() {
		}

		public int getUserId() {
			return userId;
		}

		public void setUserId(int userId) {
			this.userId = userId;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getPhone() {
			return phone;
		}

		public void setPhone(String phone) {
			this.phone = phone;
		}

		public String getUsername() {
			return username;
		}

		public void setUsername(String username) {
			this.username = username;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public Role getRole() {
			return role;
		}

		public void setRole(Role role) {
			this.role = role;
		}

		public UserStatus getStatus() {
			return status;
		}

		public void setStatus(UserStatus status) {
			this.status = status;
		}

		@Override
		public String toString() {
			return "User [userId=" + userId + ", name=" + name + ", email=" + email + ", phone=" + phone + ", username="
					+ username + ", role=" + role + ", status=" + status + "]";
		}
	    
	    


}
