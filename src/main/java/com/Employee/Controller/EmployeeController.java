package com.Employee.Controller;

import java.util.List;

import javax.naming.NameNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.Employee.Service.EmployeeService;
import com.Employee.entity.EmployeeEntity;
import com.GlobalExceptionHandler.AgeNotFoundException;

@RestController
@RequestMapping(value="/Emp/api")

public class EmployeeController 
{
	@Autowired
	EmployeeService es;
	
	@PostMapping(value="/postvalue")
	public String Postobj(@RequestBody List<EmployeeEntity> e)
	{
		return es.postobj(e);
	}
	
	@GetMapping(value="/name")
	public List<EmployeeEntity> gename(@RequestBody List<EmployeeEntity> e)
	{
		return es.gename(e);
	}
	
	@GetMapping(value="/ids/{f}")
	public EmployeeEntity geid(@RequestBody List<EmployeeEntity> m,@PathVariable Integer f)
	{
		return es.geid(f);
	}
	
	@PutMapping(value="/change/{g}")
	public String chan(@RequestBody EmployeeEntity n,@PathVariable Integer g )
	{
		return es.chan(n,g);
	}

	@DeleteMapping(value="/delete/{l}")
	public String getdel(@RequestBody EmployeeEntity k,@PathVariable Integer l )
	{
		return es.getdel(k,l);
	}
	
	@PatchMapping(value="patchwork/{p}")
	public String getpatch(@RequestBody EmployeeEntity o,@PathVariable Integer p )
	{
		return es.getpatch(o,p);
	}
	
	@DeleteMapping(value="/Delete")
	public String delall(@RequestBody List<EmployeeEntity> q)
	{
		return es.delall(q);
	}
	
	@GetMapping(value="/getnameException/{z}")
	public List<EmployeeEntity>getname(@PathVariable String z)throws NameNotFoundException
	{
		return es.getname(z);
	}
	
	@GetMapping(value="/getageException/{y}")
	public List<EmployeeEntity>getage(@PathVariable String y)throws AgeNotFoundException
	{
		return es.getage(y);
	}	
}
