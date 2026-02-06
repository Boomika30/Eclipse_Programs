package com.examplepartialclasses;

import java.util.ArrayList;
import java.util.List;

class Student {
	private String student_name;
	private int student_id;
	
	public Student(int student_id, String student_name) {
		this.student_id = student_id;
		this.student_name = student_name;
	}
	
	public String getStudentName() {
		return student_name;
	}
	
	public int getStudentId() {
		return student_id;
	}
}

class Department {
	String department_name;
	List<Student> students = new ArrayList<Student>();
	
	public Department(String department_name, List<Student> students) {
		this.department_name = department_name;
		this.students = students;
	}
	
	public List<Student> getStudents(){
		return students;
	}
}

class School {
	String school_name;
	List<Department> departments = new ArrayList<Department>();
	
	public School(String school_name, List<Department> departments) {
		this.school_name = school_name;
		this.departments = departments;
	}
	
	public int getTotalStudentsInSchool() {
		int noOfStudents = 0;
		List<Student> students;
		
		for(Department department : departments) {
			students = department.getStudents();
			
			for(Student student : students) {
				noOfStudents++;
			}
		}
		return noOfStudents;
	}
}

public class AggregationExample {
	public static void main(String[] args) {
		Student student1 = new Student(1, "Dhivya");
		Student student2 = new Student(2, "Sowmya");
		Student student3 = new Student(3, "Shalini");
		Student student4 = new Student(4, "Monisha");
		
		List<Student> maths_students_list = new ArrayList<Student>();
		maths_students_list.add(student1);
		maths_students_list.add(student2);
		
		List<Student> science_students_list = new ArrayList<Student>();
		science_students_list.add(student3);
		science_students_list.add(student4);
		
		Department department1 = new Department("Maths Department", maths_students_list);
		Department department2 = new Department("Science Department", science_students_list);
		
		List<Department> department_list = new ArrayList<Department>();
		department_list.add(department1);
		department_list.add(department2);
		
		School school = new School("GGHSS", department_list);
		
		System.out.println("Total number of students in the class: " + school.getTotalStudentsInSchool());
		
	}
}
