package com.todowebserviceapp;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

public interface TaskItemRepository extends JpaRepository<TaskItem, Long>{

	@Procedure(procedureName = "sp_insert_task")
	void insertTask(
			@Param("email") String email,
			@Param("taskName") String taskName);
	
	@Procedure(procedureName = "sp_display_task")
	List<Object[]> displayList(
			@Param("email") String email);
	
	@Procedure(procedureName = "sp_delete_task")
	void deleteTask(
			@Param("taskId") int taskId);
	
	@Procedure(procedureName = "sp_update_task")
	void updateTask(
			@Param("taskName") String taskName,
			@Param("taskId") int taskId);
}
