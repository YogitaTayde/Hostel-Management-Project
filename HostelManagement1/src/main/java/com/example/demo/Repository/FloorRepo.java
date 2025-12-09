
  package com.example.demo.Repository;
  
  import org.springframework.data.jpa.repository.JpaRepository;
  
  import com.example.demo.entity.Floor;
  
  public interface FloorRepo extends JpaRepository<Floor, Integer> {
	  int countByBuildingId(int buildingId);

  }
 