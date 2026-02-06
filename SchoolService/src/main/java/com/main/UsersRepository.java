package com.main;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface UsersRepository extends JpaRepository<Users, Long>{
	
	// insert user 
	@Procedure(procedureName = "sp_insert_users")
	void insertUser(
			@Param("username") String username,
			@Param("password") String password,
			@Param("role") String role);
	
	// select userId
	@Procedure(procedureName = "sp_select_userId")
	Integer selectUserId(
			@Param("username") String username);
	
	
	// select password
	@Procedure(procedureName = "sp_select_password")
	String selectPassword(
			@Param("userId") int userId);
	

	// select role
		@Procedure(procedureName = "sp_select_role")
		String selectRole(
				@Param("userId") int userId);
}
