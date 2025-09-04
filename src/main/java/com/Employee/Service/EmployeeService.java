package com.Employee.Service;

import java.util.List;

import javax.naming.NameNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.Employee.Dao.EmployeeDao;
import com.Employee.entity.EmployeeEntity;
import com.GlobalExceptionHandler.AgeNotFoundException;


@Service

public class EmployeeService 
{
	@Autowired
	EmployeeDao ed;
	public String postobj(@RequestBody List<EmployeeEntity> e)
	{
		return ed.postobj(e);
	}
	
	public List<EmployeeEntity> gename(@RequestBody List<EmployeeEntity> e)
	{
		return ed.gename(e);
	}
	
	public EmployeeEntity geid(Integer f)
	{
		return ed.geid(f);
	}
	
	public String chan( EmployeeEntity n,Integer g)
	{
		return ed.chan(n,g);
	} 
	
	public String getdel( EmployeeEntity k,Integer l)
	{
		return ed.getdel(k,l);
	} 
	
	public String getpatch(EmployeeEntity o,Integer p)
	{
		return ed.getpatch(o,p);
	}
	
	public String delall(@RequestBody List<EmployeeEntity> q)
	{
		return ed.delall(q);
	}
	
	public List<EmployeeEntity> getname(String z) throws NameNotFoundException
	{
		if(ed.getname(z).isEmpty())
		{
			throw new NameNotFoundException("Name Not Found");
		}
		else
		{
			return ed.getname(z);
		}
	}
	
	public List<EmployeeEntity> getage(String y)throws AgeNotFoundException
	{
		if(ed.getage(y).isEmpty())
		{
			throw new AgeNotFoundException("Age Not Found");
		}
		else
		{
			return ed.getage(y);
		}
	}
}
