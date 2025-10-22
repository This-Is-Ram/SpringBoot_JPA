package com.ram12.SpringBootMVC;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ram12.SpringBootMVC.model.Alien;

public interface AlienRepo extends JpaRepository<Alien, Integer> {


//	List<Alien> findByAName(String name);
	
	@Query("select a from Alien a where a.AName = :AName order by a.AId desc")
	List<Alien> find(@Param("AName")String AName);
	
	Alien findByAId(int id);


	}
