package com.example.demo.Repository;

import com.example.demo.Model.StuDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface StuRepository extends JpaRepository<StuDetails, Integer> {
}
