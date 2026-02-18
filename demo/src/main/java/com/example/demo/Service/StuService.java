package com.example.demo.Service;


import com.example.demo.Model.StuDetails;
import com.example.demo.Repository.StuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
public class StuService {

    @Autowired
    StuRepository stuRepository;


    public void savestu(StuDetails stuDetails)
    {
        stuRepository.save(stuDetails);
    }

    public void saveall(List<StuDetails> stuDetails)
    {
        stuRepository.saveAll(stuDetails);
    }

    public List<StuDetails> findall()
    {
        return stuRepository.findAll();
    }

    public StuDetails findbyrollno(int rollno){

        return stuRepository.findById(rollno).get();
    }

    public StuDetails findbyroll(int rollno){

        return stuRepository.findById(rollno).get();
    }

}
