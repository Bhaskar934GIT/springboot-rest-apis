package com.api.entity;

import com.api.dto.EmployeeDto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmailid(String emailid);

    boolean existsByMobile(String mobile);


}