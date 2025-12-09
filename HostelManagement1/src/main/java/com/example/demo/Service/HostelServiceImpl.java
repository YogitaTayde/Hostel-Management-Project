package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.HostelDTO;
import com.example.demo.Repository.BuildingRepo;
import com.example.demo.Repository.HostelRepo;
import com.example.demo.Repository.OrganizationRepo;
import com.example.demo.controller.HostelController;
import com.example.demo.entity.Building;
import com.example.demo.entity.Hostel;
import com.example.demo.entity.Organization;

@Service
public class HostelServiceImpl implements HostelService {

	@Autowired
	HostelRepo hostelRepo;

	@Autowired
	BuildingRepo buildingRepo;

	@Autowired
	OrganizationRepo or;

	@Override
	public void saveHostel(HostelDTO dto, int oId) {
		Organization organization = or.findById(oId).get();
		int next = organization.getNoOfHostels() + 1;

		Hostel h = new Hostel();
		h.setName(dto.getName());
		h.setAddress(dto.getAddress());
		h.setCapacity(dto.getCapacity());
		h.setContactNo(dto.getContactNo());
		h.setType(dto.getType());
		h.setWebsite(dto.getWebsite());
		h.setNo_Of_Buildings(0);
		h.setMaxbuildings(dto.getMaxBuildings());
		h.setOrganization(organization);
		/*
		 * Hostel sh = hostelRepo.save(h); List<Building> lb = dto.getBuildings(); for
		 * (Building b : lb) { b.setHostel(sh); buildingRepo.save(b); }
		 */
		Hostel h2 = hostelRepo.save(h);

	}

	@Override

	public List<Hostel> getAllHostels() {

		return hostelRepo.findAll();
	}

	@Override
	public Hostel getHostelById(int id) {
		// TODO Auto-generated method stub
		return hostelRepo.findById(id).get();
	}

	@Override
	public void deleteAllHostels() {
		// TODO Auto-generated method stub
		hostelRepo.deleteAll();
	}

	@Override
	public void deleteHostelById(int id) {
		// TODO Auto-generated method stub
		hostelRepo.deleteById(id);
	}
}
