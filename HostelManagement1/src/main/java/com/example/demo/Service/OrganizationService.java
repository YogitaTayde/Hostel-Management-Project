package com.example.demo.Service;

import java.util.List;

import com.example.demo.entity.Organization;

public interface OrganizationService {
void addOrganization(Organization o);
Organization getOrganization(int id);
 List<Organization> getAllOrganization();
void deleteOrganization(int id);
void deleteOrganizations();

}
