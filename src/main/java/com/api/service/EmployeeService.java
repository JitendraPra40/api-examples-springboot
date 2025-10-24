package com.api.service;

import com.api.dto.EmployeeDto;
import com.api.entity.Employee;
import com.api.exception.ResourceNotFoundException;
import com.api.repository.EmployeeRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.sql.SQLOutput;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public EmployeeDto saveEmployee(EmployeeDto employeeDto){
        Employee emp = new Employee();
        BeanUtils.copyProperties(employeeDto,emp);
        Employee employee = employeeRepository.save(emp);
        BeanUtils.copyProperties(employee,employeeDto);
        return employeeDto;
    }

    public void deleteRegistration(long id) {
        Optional<Employee> opEmp = employeeRepository.findById(id);
        if(opEmp.isPresent()) {
            Employee employee = opEmp.get();
            employeeRepository.deleteById(id);

        }else{
            throw new ResourceNotFoundException("No record found "+"with id: " + id);
        }
    }

    public void updateRegistration(long id, EmployeeDto employeeDto) {
        Employee employee = employeeRepository.findById(id).get();
        employee.setName(employeeDto.getName());
        employee.setEmail(employeeDto.getEmail());
        employee.setMobile(employeeDto.getMobile());
        employeeRepository.save(employee);
    }


    public List<Employee> getRegistration(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name())
                ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();

        Pageable page = PageRequest.of(pageNo,pageSize, sort);
        Page<Employee> p = employeeRepository.findAll(page);
        List<Employee> employees = p.getContent();

        System.out.println(p.getNumber());
        System.out.println(p.getSize());
        System.out.println(p.getTotalPages());
        System.out.println(p.getTotalElements());
        System.out.println(page.getPageNumber());
        System.out.println(page.getPageSize());
        return employees;
    }
}
