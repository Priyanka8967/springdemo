package com.priyanka.springbootwebproject.controller;

import com.priyanka.springbootwebproject.dto.EmployeeDto;
import com.priyanka.springbootwebproject.exception.ResourceNotFound;
import com.priyanka.springbootwebproject.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> getEmployeeDetail(@PathVariable int id) throws ResourceNotFound {
        Optional<EmployeeDto> employeeDto =  employeeService.getEmpDetails(id);
        return employeeDto.map(emp -> ResponseEntity.ok(emp))
                .orElseThrow(()-> new ResourceNotFound("Resource not found"));

        //        if(employeeDto==null)
//            return ResponseEntity.notFound().build();
//        return ResponseEntity.ok(employeeDto);
    }

    @GetMapping()
    public ResponseEntity<List<EmployeeDto>> getAllEmployee(){
        return new ResponseEntity<>(employeeService.getAllEmployee(), HttpStatus.FOUND);
    }

    @PostMapping("/add")
    public ResponseEntity<EmployeeDto> addEmployee(@RequestBody @Valid EmployeeDto emp){
        return new ResponseEntity<>(employeeService.addEmp(emp), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable int id, @RequestBody EmployeeDto emp){
        return new ResponseEntity<>(employeeService.updateEmployee(id, emp), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteEmployee(@PathVariable int id){

         boolean result =  employeeService.deleteEmployee(id);
         if(!result)
             return ResponseEntity.notFound().build();
         return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<EmployeeDto> updatePartialEmployeeById(@RequestBody Map<String, Object> empDto
                                                    , @PathVariable int id){
        EmployeeDto result =  employeeService.updatePartialEmployeeById(empDto, id);
        if(result==null)
            return ResponseEntity.notFound().build();
        return new ResponseEntity<>(result, HttpStatus.ACCEPTED);
    }
}
