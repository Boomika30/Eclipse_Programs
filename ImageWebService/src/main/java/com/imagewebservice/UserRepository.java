package com.imagewebservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
	
	@Procedure(procedureName = "sp_insert_user_details")
	void insertDetails(
			@Param("username") String username,
	        @Param("imageData") byte[] imageData,
	        @Param("light") float lightValue,
	        @Param("proximity") float proximityValue,
	        @Param("accel") float accelValue,
	        @Param("loc") String location,
	        @Param("temp") float temperature);
}
