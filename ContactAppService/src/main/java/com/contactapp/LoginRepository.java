package com.contactapp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface LoginRepository extends JpaRepository<LoginUser, Long>{
	
	@Procedure(procedureName = "sp_login_user")
	void loginUser(
			@Param("userId") int userId);
}
