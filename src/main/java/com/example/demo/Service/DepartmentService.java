package com.example.demo.Service;


import com.example.demo.Model.Department;
import com.example.demo.Repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {


    @Autowired
    private DepartmentRepository departmentRepository;


    public void save(Department department){
        departmentRepository.save(department);
    }


    public void saveAll(List<Department> d){
        departmentRepository.saveAll(d);
    }


    public List<Department> getAll() {
        return departmentRepository.findAll();
    }

    public Department getbyid(Long id){
        return departmentRepository.findById(id).orElseThrow();
    }

    public String deletebyid(Long id){
        if (!departmentRepository.existsById(id)) {
            return "department not found";
        }
        departmentRepository.deleteById(id);
        return "department delete sucessfully";
    }
}
