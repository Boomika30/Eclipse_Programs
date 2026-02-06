package com.usercrudapp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
	
	// signUp data
	@Procedure(procedureName = "sp_signUp")
	void signUp(
			@Param("username") String username,
		    @Param("age") int age,
		    @Param("email") String email);
	
	
	// select Id data
	@Procedure(procedureName = "sp_selectId")
	int selectUserId(
			@Param("username") String username,
			@Param("email") String email);
}
