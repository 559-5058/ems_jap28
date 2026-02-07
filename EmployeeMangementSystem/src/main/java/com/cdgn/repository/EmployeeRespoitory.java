package com.cdgn.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cdgn.model.Employee;
@Repository
public interface EmployeeRespoitory extends JpaRepository<Employee, Integer>{
	public Optional<Employee> findByEmailAndPassword(String email,String password);
}
