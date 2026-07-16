package com.priyanka.springbootwebproject.service;

import com.priyanka.springbootwebproject.config.MapperConfig;
import com.priyanka.springbootwebproject.dto.EmployeeDto;
import com.priyanka.springbootwebproject.model.Employee;
import com.priyanka.springbootwebproject.repo.EmployeeRepo;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepo employeeRepo;

    private final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepo employeeRepo, ModelMapper modelMapper) {
        this.employeeRepo = employeeRepo;
        this.modelMapper = modelMapper;
    }

    public Optional<EmployeeDto> getEmpDetails(int id) {
        Optional<Employee> emp = employeeRepo.findById(id);

        return emp.map(emp1->modelMapper.map(emp1,EmployeeDto.class));
    }

    public List<EmployeeDto> getAllEmployee() {
        List<Employee> allEmp = employeeRepo.findAll();
        return allEmp.stream()
                .map(emp -> modelMapper.map(emp, EmployeeDto.class))
                .collect(Collectors.toList());
    }

    public EmployeeDto addEmp(EmployeeDto empDto) {
        Employee emp = modelMapper.map(empDto, Employee.class);
        employeeRepo.save(emp);
        return modelMapper.map(emp, EmployeeDto.class);
    }

    public EmployeeDto updateEmployee(int id, EmployeeDto empDto) {

        Employee emp = modelMapper.map(empDto, Employee.class);
        emp.setId(id);
        Employee savedEmp = employeeRepo.save(emp);
        return modelMapper.map(savedEmp,EmployeeDto.class);
    }

    public boolean userExists(int id){
        return employeeRepo.existsById(id);
    }

    public boolean deleteEmployee(int id) {
        if(!userExists(id)){
            return false;
        }else{
            employeeRepo.deleteById(id);
            return true;
        }
    }

    public EmployeeDto updatePartialEmployeeById(Map<String, Object> empDto, int id) {
        if(!userExists(id))
            return null;
        Employee emp = employeeRepo.findById(id).get();
        empDto.forEach((field, value) ->{
            Field fieldToBeUpdated = ReflectionUtils.findField(Employee.class, field);
            fieldToBeUpdated.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdated, emp, value);
        });
        return modelMapper.map(employeeRepo.save(emp),EmployeeDto.class);
    }
}
