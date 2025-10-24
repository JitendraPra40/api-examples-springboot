package com.api.controller;


import com.api.dto.ApiResponse;
import com.api.dto.EmployeeDto;
import com.api.entity.Employee;
import com.api.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/save")
    public ResponseEntity<?> saveEmployee(
            @Valid @RequestBody EmployeeDto employeeDto,
            BindingResult result
            ){

        if(result.hasErrors()){
            ApiResponse<String> response = new ApiResponse<>();
            response.setMessage(result.getFieldErrors().toString());
            response.setStatusCode(500);
            response.setData("Invalid input");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        EmployeeDto responseDto = employeeService.saveEmployee(employeeDto);
        ApiResponse<EmployeeDto> response = new ApiResponse<>();
        response.setMessage("Record is successfully saved");
        response.setStatusCode(201);
        response.setData(responseDto);
        return new ResponseEntity<ApiResponse>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ApiResponse> deleteRegistration(@RequestParam long id){
        employeeService.deleteRegistration(id);
        ApiResponse<String> response = new ApiResponse<>();
        response.setMessage("record is deleted");
        response.setStatusCode(200);
        response.setData("deleted");
        return new ResponseEntity<ApiResponse>(response, HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> updateRegistration(
            @RequestParam long id,
            @RequestBody EmployeeDto employeeDto
            ){
        ApiResponse<String> response = new ApiResponse<>();
        response.setMessage("updated");
        response.setStatusCode(200);
        response.setData("completed");
        employeeService.updateRegistration(id, employeeDto);
        return new ResponseEntity<ApiResponse>(response, HttpStatus.OK);
    }
//http://localhost:8080/api/v1/employee/all?pageNo=0&pageSize&sortBy=name&sortDir=desc
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Employee>>> getAllEmployees(
            @RequestParam(name = "pageNo", defaultValue = "0",required = false) int pageNo,
            @RequestParam(name = "pageSize", defaultValue = "4", required = false) int pageSize,
            @RequestParam(name = "sortBy", defaultValue = "name", required = false) String sortBy,
            @RequestParam(name = "sortDir", defaultValue = "ASC", required = false) String  sortDir
    ){

        List<Employee> employees = employeeService.getRegistration(pageNo, pageSize, sortBy, sortDir);
        ApiResponse<List<Employee>> response = new ApiResponse<>();
        response.setMessage("All Employee Registrations");
        response.setStatusCode(200);
        response.setData(employees);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
