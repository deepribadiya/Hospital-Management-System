package com.example.demo.Controller;


import com.example.demo.Model.Department;
import com.example.demo.Service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("admin/department")
public class DepartmentController {


    @Autowired
    private DepartmentService departmentService;


    @PostMapping("savedeparment")
    public void savedeparment(@RequestBody Department department){
        departmentService.save(department);
    }

    @PostMapping("savealldepartment")
    public void savealldeparment(@RequestBody List<Department> d){
         departmentService.saveAll(d);
    }

    @GetMapping("getalldepartment")
    public ResponseEntity<List<Department>> getAll() {
        return ResponseEntity.ok(departmentService.getAll());
    }

    @GetMapping("{id}")
    public Department getbyid(@PathVariable Long id){
        return departmentService.getbyid(id);
    }


    @DeleteMapping("{id}")
    public String delete(@PathVariable Long id){
         departmentService.deletebyid(id);
        return "department delete sucessfully";
    }




}
