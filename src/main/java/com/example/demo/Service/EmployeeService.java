package com.example.demo.Service;

import com.example.demo.Entity.Employee;
import com.example.demo.Repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepo employeeRepo;

    public Employee addEmp(Employee employee){
        return employeeRepo.save(employee);
    }


    public List<Employee> getAllEmp(){
        List<Employee> all = null;
        try {
            all = employeeRepo.findAll();
        } catch (DataAccessException e){

        }
        return all;
    }

    public Optional<Employee> getEmpById(Integer id){
        return employeeRepo.findById(id);
    }

    public List<Employee> getEmpByFirstName(String firstName){
        return employeeRepo.findByFirstName(firstName);
    }

    public Employee updateEmployee(Employee employee){
        Optional<Employee> optionalEmployee = getEmpById(employee.getEmployeeId());
        if (optionalEmployee.isPresent()){
            employee = employeeRepo.save(employee);
        }
        return employee;
    }

    public Employee patchEmployee(Employee dto){
        Optional<Employee> optionalEmployee = getEmpById(dto.getEmployeeId());
        if (optionalEmployee.isPresent()){
            Employee entity = optionalEmployee.get();
            if (Objects.nonNull(dto.getFirstName())){
                entity.setFirstName(dto.getFirstName());
            }
            if (Objects.nonNull(dto.getLastName())){
                entity.setLastName(dto.getLastName());
            }
            if (Objects.nonNull(dto.getCompany())){
                entity.setCompany(dto.getCompany());
            }
            if (Objects.nonNull(dto.getPhoneNumber())){
                entity.setPhoneNumber(dto.getPhoneNumber());
            }
            return employeeRepo.save(entity);
        }
        return null;
    }
}
