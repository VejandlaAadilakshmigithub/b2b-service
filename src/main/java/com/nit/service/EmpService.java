package com.nit.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.nit.model.EmployeeEntity;
import com.nit.repositary.Emprepositary;

@Service
public class EmpService {
	private Emprepositary rEmprepositary;
	
	public List<EmployeeEntity> getAllEmployeeEntities(){
		return rEmprepositary.findAll();
	}
	
	public EmployeeEntity getEmployeeEntityByIdEntity(int id) {
		return rEmprepositary.findById(id).orElse(null);
	}
	
	public EmployeeEntity addEmployeeEntity(EmployeeEntity employeeEntity) {
		return rEmprepositary.save(employeeEntity);
	}

	public EmployeeEntity updatEmployeeEntity(int id ,EmployeeEntity updateEMp) {
		EmployeeEntity employeeEntity = rEmprepositary.findById(id).orElse(null);
		if(employeeEntity != null) {
			employeeEntity.setNameString(updateEMp.getNameString());
			employeeEntity.setRoleString(updateEMp.getRoleString());
			
			return rEmprepositary.save(employeeEntity);
		}
		return null;
		
	}
	public String deleteEmpString(int id) {
		rEmprepositary.deleteById(id);
		
		return "EMp deleted successfully";
	}
}
