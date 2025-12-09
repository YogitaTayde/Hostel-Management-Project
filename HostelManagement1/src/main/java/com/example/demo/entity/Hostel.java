package com.example.demo.entity;

import java.awt.Image;
import java.util.List;

import org.hibernate.boot.spi.AbstractDelegatingMetadataBuildingOptions;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Data
@Entity
public class Hostel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String address;
	private int capacity;
	private String contactNo;
	private String type;
	private int maxbuildings;
	private int no_Of_Buildings;

	private String website;
	@OneToMany(mappedBy = "hostel", cascade = CascadeType.ALL)
	@JsonBackReference
	private List<Building> building;

	@ManyToOne
	@JoinColumn(name = "organizationId")
	private Organization organization;
}
