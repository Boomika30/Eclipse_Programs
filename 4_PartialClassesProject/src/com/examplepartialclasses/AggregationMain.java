package com.examplepartialclasses;

// Aggregation - Has-A relationship
class Skills {
	private String skill;
	
	public Skills() {
		
	}
	
	public Skills(String skill) {
		this.skill = skill;
	}
	
	public String getSkill() {
		return skill;
	}
	
	public void setSkill(String skill) {
		this.skill = skill;
	}
	
	String displaySkill() {
		return skill;
	}
}

class Students {
	private String name;
	private String standard;
	private int age;
	private Skills skill;
	
	public Students() {
		
	}
	
	public Students(String name, String standard, int age, Skills skill) {
		this.name = name;
		this.standard = standard;
		this.age = age;
		this.skill = skill;
	}
	
	public String getName() {
		return name;
	}
	
	public String getStandard() {
		return standard;
	}
	
	public int getAge() {
		return age;
	}
	
	public Skills getSkill() {
		return skill;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setStandard(String standard) {
		this.standard = standard;
	}
	
	public void setAge(int age) {
		this.age = age;
	}
	
	public void setSkill(Skills skill) {
		this.skill = skill;
	}
	
	String displayStudent() {
		return name + ", " + standard + ", " + age + skill.displaySkill();
	}
}

// Independent on each other
public class AggregationMain {
	public static void main(String[] args) {
		// if the student is deleted the skills will exists -aggregation
		Skills skill = new Skills("[Drawing, Painting, Writing Story]");
		Students student = new Students("Dhivya", "5th std", 15, skill);
		System.out.println(skill.displaySkill());
		System.out.println(student.displayStudent());
	}
}
