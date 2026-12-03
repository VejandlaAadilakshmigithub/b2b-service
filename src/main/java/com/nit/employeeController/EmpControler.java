package com.nit.employeeController;

import java.security.PublicKey;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nit.model.EmployeeEntity;
import com.nit.repositary.Emprepositary;

@RestController
public class EmpControler {
	private Emprepositary emprepositary;
	
	@GetMapping
	public List<EmployeeEntity> getAllEmployees(){
		
		return emprepositary.findAll();
		}
	
	@GetMapping("/{id}")
	public EmployeeEntity getEmployeeByIdString(int d) {
		return emprepositary.findById(d).orElse(null);
		}
	
	@PostMapping
	public String addEmpString(@RequestBody EmployeeEntity en) {
		 emprepositary.save(en);
		 return "emp added succesfully";
	}
	
	@PutMapping("/{id}")
	public String updateEmp(@PathVariable int id, @RequestBody EmployeeEntity updatEntity) {
		EmployeeEntity employeeEntity = emprepositary.findById(id).orElse(null);
		if(employeeEntity != null) {
			employeeEntity.setId(updatEntity.getId());
			employeeEntity.setNameString(updatEntity.getNameString());
			emprepositary.save(employeeEntity); 
			 return "emp updated succesfully";
		}
		return "not found";
	}
	@DeleteMapping("/{id}")
	public String deleString(@PathVariable int id) {
		if(emprepositary.existsById(id)) {
			emprepositary.deleteById(id);
			return "emp deleted succesfully";
		}
		return "Emp not found";
		
	}

}
