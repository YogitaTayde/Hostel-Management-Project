package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Building;
import com.example.demo.entity.Hostel;

import jakarta.persistence.Id;

public interface BuildingRepo extends JpaRepository<Building, Integer>  {
   
}
