package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.Bed;

public interface BedRepo extends JpaRepository<Bed, Integer> {
	@Query(
			  value = "SELECT b.* FROM bed b " +
			          "JOIN room r ON b.room_id = r.id " +
			          "JOIN floor f ON r.floor_id = f.id " +
			          "JOIN building bu ON f.building_id = bu.id " + 
			          "JOIN hostel h ON bu.hostel_id = h.id " +
			          "WHERE b.status = 'Available' " +
			          "AND b.sharing = :sharing " +
			          "AND h.id = :hostelId",
			  nativeQuery = true
			)
			List<Bed> findBySharingAndHostelId(
			       
			        @Param("hostelId") int hostelId, @Param("sharing") Integer sharing
			);


}
	
