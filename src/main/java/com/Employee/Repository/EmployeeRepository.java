package com.Employee.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Employee.entity.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity,Integer>
{
	@Query(value="Select z from EmployeeEntity z where name=?1 ")
	public List<EmployeeEntity>getname(String z);
	
	@Query(value="Select y from EmployeeEntity y where age=?1 ")
	public List<EmployeeEntity>getage(String y);
}
