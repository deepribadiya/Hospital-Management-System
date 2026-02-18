package com.example.demo.Controller;

import com.example.demo.Model.StuDetails;
import com.example.demo.Service.StuService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("student")


public class StuController {

    @Autowired
    StuService stuService;

    @PostMapping("save")
    public void save(@RequestBody StuDetails stuDetails){

        stuService.savestu(stuDetails);
    }

    @PostMapping("saveall")
    public void saveall(@RequestBody List<StuDetails> stuDetails){
        stuService.saveall(stuDetails);
    }

    @GetMapping("findall")
    public List<StuDetails> findall(){
        return stuService.findall();
    }

    @GetMapping("findbyrollno/{rollno}")
    public StuDetails findbyrollno(@PathVariable int rollno)
    {
        return stuService.findbyrollno(rollno);
    }

    @GetMapping("findbyrollno")
    public StuDetails findbyroll(@PathParam (value = "rollno") int rollno)
    {
        return stuService.findbyroll(rollno);
    }

}
