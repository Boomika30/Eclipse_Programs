package com.todowebserviceapp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
	
	@Procedure(procedureName = "sp_insert")
	void insertUser(
			@Param("name") String username,
			@Param("email") String email,
			@Param("pswd") String password);
	
	@Procedure(procedureName = "sp_ret_regId")
	int selectRegId(
			@Param("email") String email,
			@Param("password") String password);
}
