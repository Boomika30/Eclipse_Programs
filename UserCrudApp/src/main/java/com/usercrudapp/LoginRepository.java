package com.usercrudapp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

public interface LoginRepository extends JpaRepository<LoginUser, Long>{

	// login data
	@Procedure("sp_loginUser")
	void loginUser(
			@Param("userId") int userId);
	
}
