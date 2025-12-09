package com.example.demo.Service;


import java.util.List;

import com.example.demo.DTO.HostelDTO;
import com.example.demo.entity.Hostel;

public interface HostelService {
void saveHostel(HostelDTO dto, int oId);
 List<Hostel> getAllHostels();
 Hostel getHostelById(int id);
 void deleteAllHostels();
 void deleteHostelById(int id);
 
 }
