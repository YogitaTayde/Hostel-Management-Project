
package com.example.demo.entity;

import java.util.List;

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
public class Floor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private int floor_no;
	private int noOfRooms;

	@ManyToOne
	@JoinColumn(name = "Building_id", referencedColumnName = "id")
	private Building building;

	@OneToMany(mappedBy = "floor", cascade = CascadeType.ALL)
	private List<Room> rooms;

}
