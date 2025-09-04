package com.Employee.Dao;

import java.util.List;

import javax.naming.NameNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.Employee.Repository.EmployeeRepository;
import com.Employee.entity.EmployeeEntity;
import com.GlobalExceptionHandler.AgeNotFoundException;

@Repository

public class EmployeeDao 
{
	@Autowired
	EmployeeRepository er;
	
	public String postobj(@RequestBody List<EmployeeEntity> e)
	{
		er.saveAll(e);
		return "Saved Successfully";
	}
	
	public List<EmployeeEntity> gename(@RequestBody List<EmployeeEntity> e)
	{
		return er.findAll();
	}
	
	public EmployeeEntity geid(Integer f)
	{
		return er.findById(f).orElse(null);
	}
	
	@PutMapping(value="/change")
	public String chan(EmployeeEntity n ,@PathVariable Integer g )
	{
		EmployeeEntity x=er.findById(g).get();
		x.setname(n.getname());
		x.setage(n.getage());
		x.setgender(n.getgender());
		x.setsalary(n.getsalary());
		x.setexp(n.getexp());
		er.save(x);
		return "Updated Sucessfully";
	}
	
	@DeleteMapping(value="/delete/{l}")
	public String getdel(EmployeeEntity k , Integer l )
	{
		EmployeeEntity x=er.findById(l).get();
		er.delete(x);
		return "Delete SuccessFully";
	}
	
	@PatchMapping(value="/patch")
	public String getpatch(EmployeeEntity o,Integer p)
	{
		EmployeeEntity x=er.findById(p).get();
		x.setname(o.getname());
		er.save(x);
		return "patch Successfully";
	}
	
	public String delall(@RequestBody List<EmployeeEntity> q)
	{
		er.deleteAll(q);
		return "Delete Successfully";
	}
	
	public List<EmployeeEntity> getname(String z) throws NameNotFoundException
	{
		return er.getname(z);
	}
	
	public List<EmployeeEntity> getage(String y)throws AgeNotFoundException
	{
		return er.getage(y);
	}
}
