package com.diarywebservice;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DiaryRepository extends JpaRepository<Diary, Long>{
	
	// insert diary content
	@Procedure(procedureName = "sp_insert_diary")
	void insertDiary(
			@Param("name") String username,
			@Param("heading") String title,
			@Param("summary") String description );
	
	// display the diary contents
	@Procedure(procedureName = "sp_get_diary_entries")
	List<Object[]> displayDiary(
			@Param("Username") String username );
	
	// delete diary content
	@Procedure(procedureName = "sp_delete_diary")
	void deleteDiary(
			@Param("diary_id") int diaryId);
	
		// update diary content
	@Procedure(procedureName = "sp_update_diary")
	void updateDiary(
			@Param("heading") String title,
			@Param("summary") String description,
			@Param("diary_id") int diaryId ); 
	
}
