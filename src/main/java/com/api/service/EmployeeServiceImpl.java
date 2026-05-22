package com.api.service;

import com.api.dto.EmployeeDto;
import com.api.dto.EmployeeResponseDto;
import com.api.entity.Employee;
import com.api.entity.EmployeeRepository;
import com.api.exception.RecordNotFoundException;
import org.springframework.beans.BeanUtils;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class EmployeeServiceImpl implements EmployeeService {


    private EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, Environment environment) {

        this.employeeRepository = employeeRepository;

    }

    @Override
    public EmployeeDto addEmployee(EmployeeDto employeeDto) {


        Employee emp=new Employee();
        BeanUtils.copyProperties(employeeDto,emp);

        if (employeeRepository.existsByEmailid(employeeDto.getEmailid())) {
            throw new RuntimeException("-----Email already exists----");
        }

        if (employeeRepository.existsByMobile(employeeDto.getMobile())) {
            throw new RuntimeException("-----Mobile number already exists----");
        }

        Employee savedEmployee=employeeRepository.save(emp);

        BeanUtils.copyProperties(savedEmployee,employeeDto);

        return employeeDto;
    }

    @Override
    public void deleteEmployee(long id) {
          employeeRepository.deleteById(id);

    }

    @Override
    public EmployeeDto findEmployeeById(long id) {
        Optional<Employee> optemp = employeeRepository.findById(id);
        if(optemp.isPresent()){
            Employee emp=optemp.get();
            EmployeeDto Dto=new EmployeeDto();
            BeanUtils.copyProperties(emp,Dto);
            return Dto;
        }else {
            throw new RecordNotFoundException("No Record Found");
        }
    }

    @Override
    public void updateEmployee(long id, EmployeeDto employeeDto) {

    }



    @Override
    public EmployeeResponseDto getAllEmployees(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort=sortDir.equalsIgnoreCase("asc")? Sort.by(Sort.Direction.ASC,sortBy):Sort.by(Sort.Direction.DESC,sortBy);
        Pageable pageable = PageRequest.of(pageNo,pageSize,sort);
        Page<Employee> pageEmp = employeeRepository.findAll(pageable);
        List<Employee> employees=pageEmp.getContent();
        List<EmployeeDto> dtos=new ArrayList<>();
        for(Employee e:employees){
            EmployeeDto dto=new EmployeeDto();
            BeanUtils.copyProperties(e,dto);
            dtos.add(dto);
        }

        EmployeeResponseDto response = new EmployeeResponseDto();

        response.setContent(dtos);
        response.setPageNo(pageEmp.getNumber());
        response.setPageSize(pageEmp.getSize());
        response.setTotalElements(pageEmp.getTotalElements());
        response.setTotalPages(pageEmp.getTotalPages());
        response.setLastPage(pageEmp.isLast());

        return response;

    }
}
