package com.todowebserviceapp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

public interface LoginUserRepository extends JpaRepository<LoginUser, Long>{
	
	@Procedure(procedureName = "sp_insert_login")
	void insertLogin(
			@Param("regId") int userId);

}
