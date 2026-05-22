package com.api.controller;

import com.api.dto.APIResponse;
import com.api.dto.EmployeeDto;
import com.api.dto.EmployeeResponseDto;
import com.api.entity.Employee;
import com.api.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {

        this.employeeService = employeeService;
    }


    @PostMapping("/add")
    public ResponseEntity<APIResponse<EmployeeDto> > saveEmployee(@RequestBody EmployeeDto employeeDto) {
         EmployeeDto emp =employeeService.addEmployee(employeeDto);
        APIResponse<EmployeeDto>  response=new APIResponse<>();
        if(emp!=null){
           response.setMessage("Created");
           response.setStatus(201);
           response.setData(emp);
           return  new ResponseEntity<>(response, HttpStatus.CREATED);
    }else{
            response.setMessage("Something went wrong");
            response.setStatus(500);
            response.setData(emp);
            return  new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @DeleteMapping("/delete")
    public ResponseEntity<APIResponse<String>> deleteEmployee(
            @RequestParam long id
    ){

        employeeService.deleteEmployee(id);
        APIResponse<String> response=new APIResponse<>();
        response.setMessage("Created");
        response.setStatus(500);
        response.setData("permanentely deleted from database");

        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<EmployeeDto>> getEmployeeById(
            @PathVariable long id
    ){

        EmployeeDto employeeDto=employeeService.findEmployeeById(id);
        APIResponse<EmployeeDto> response=new APIResponse<>();
        response.setMessage("Fetch data");
        response.setStatus(200);
        response.setData(employeeDto);

        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<APIResponse<?>> getAllEmployees(
              @RequestParam(name="pageNo", defaultValue = "0",required = false) int pageNo,
              @RequestParam(name="pageSize", defaultValue = "5",required = false) int pageSize,
              @RequestParam(name="sortBy", defaultValue = "id",required = false) String sortBy,
              @RequestParam(name="sortDir", defaultValue = "asc",required = false) String sortDir
    ){

        EmployeeResponseDto responseEmployeeDto = employeeService.getAllEmployees(pageNo,pageSize,sortBy,sortDir);
        APIResponse<EmployeeResponseDto> response=new APIResponse<>();
        response.setMessage("Fetch data");
        response.setStatus(200);
        response.setData(responseEmployeeDto);

        return new ResponseEntity<>(response,HttpStatus.OK);


    }
}
