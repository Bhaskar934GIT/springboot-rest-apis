package com.api.service;

import com.api.dto.APIResponse;
import com.api.dto.EmployeeDto;
import com.api.dto.EmployeeResponseDto;

import java.util.List;

public interface EmployeeService {

    public EmployeeDto addEmployee(EmployeeDto employeeDto);

    public void deleteEmployee(long id);

    public EmployeeDto findEmployeeById(long id);

    public void updateEmployee(long id, EmployeeDto employeeDto);

    EmployeeResponseDto getAllEmployees(int pageNo, int pageSize, String sortBy, String sortDir);
}
