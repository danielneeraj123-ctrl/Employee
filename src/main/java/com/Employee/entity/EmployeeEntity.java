package com.Employee.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="EmployeeTable")

public class EmployeeEntity 
{
	@Id
	@GeneratedValue (strategy=GenerationType.IDENTITY)

	private int id;
	private String name;
	private int age;
	private String gender;
	private int salary;
	private int exp;
	
	public void setId(int id)
	{
		this.id=id;
	}
	public int getID()
	{
		return id;
	}
	
	public void setname(String name)
	{
		this.name=name;
	}
	public String getname()
	{
		return name;
	}
	
	
	public void setage(int age)
	{
		this.age=age;
	}
	public int getage()
	{
		return age;
	}
	
	public void setgender(String gender)
	{
		this.gender=gender;
	}
	public String getgender()
	{
		return gender;
	}
	
	public void setsalary(int salary)
	{
		this.salary=salary;
	}
	public int getsalary()
	{
		return salary;
	}
	
	public void setexp(int exp)
	{
		this.exp=exp;
	}
	public int getexp()
	{
		return exp;
	}
}
