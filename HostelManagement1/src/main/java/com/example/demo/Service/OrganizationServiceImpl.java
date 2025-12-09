package com.example.demo.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.Repository.OrganizationRepo;
import com.example.demo.entity.Organization;

@Service
public class OrganizationServiceImpl implements OrganizationService {
	@Autowired
	OrganizationRepo organizationRepo;

	@Override
	public void addOrganization(Organization organization) {
		organizationRepo.save(organization);
	}

	@Override
	public Organization getOrganization(int id) {
		Organization organization = organizationRepo.findById(id).get();
		return organization;
	}
	
	public List<Organization> getAllOrganization() {
	return	organizationRepo.findAll();
	}
	public void deleteOrganization(int id) {
		 organizationRepo.deleteById(id);
	}
	public void deleteOrganizations() {
		organizationRepo.deleteAll();
		
	}

}
