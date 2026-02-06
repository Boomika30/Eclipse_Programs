package com.main;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;


public interface LoginRepository extends JpaRepository<UserLogin, Long>{
	
	// user login
	@Procedure(procedureName = "sp_login_user")
	void userLogin(
			@Param("userId") int userId);
}
