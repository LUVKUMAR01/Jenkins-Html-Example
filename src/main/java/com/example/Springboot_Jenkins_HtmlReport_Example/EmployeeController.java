package com.example.Springboot_Jenkins_HtmlReport_Example;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	@Autowired 
	EmployeeRepository erepo;
	
	@RequestMapping("/test")
	public String test() {
		return "This is the testing";
	}
	
	@RequestMapping("/save")
	public Employee save(@RequestBody Employee emp) {
		return erepo.save(emp);
	}
	
	@RequestMapping("/all")
	public List all() {
		return erepo.findAll();
	}

}
