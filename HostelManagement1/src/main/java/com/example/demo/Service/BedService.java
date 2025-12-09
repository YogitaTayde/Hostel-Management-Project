package com.example.demo.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import com.example.demo.DTO.BedDTO;
import com.example.demo.DTO.VacantBedDto;
import com.example.demo.entity.Bed;

public interface BedService {
void saveBed(BedDTO  dto,int rID);
void getBed(int id);
List<VacantBedDto> getVacantBeds(int hostelId, Integer sharing);
Page<Bed> findEmployeePage(int pageNo,int size, String sortBy);
}
