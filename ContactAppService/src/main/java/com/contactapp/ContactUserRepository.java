package com.contactapp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactUserRepository extends JpaRepository<User, Long>{
	
	@Procedure(procedureName = "sp_insert_user")
	void insertUser(
			@Param("username") String username,
			@Param("email") String email,
			@Param("password") String password);
	
	@Procedure(procedureName = "sp_select_ID")
	Integer selectID(
			@Param("user_email") String email,
			@Param("pswd") String password);
}
