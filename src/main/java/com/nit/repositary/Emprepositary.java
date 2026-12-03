package com.nit.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.model.EmployeeEntity;

public interface Emprepositary extends JpaRepository<EmployeeEntity, Integer> {

}
