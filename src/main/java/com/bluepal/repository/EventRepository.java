package com.bluepal.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bluepal.model.Event;
@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
	
	 List<Event> findByLocationContainingIgnoreCase(String location);
	 
	    List<Event> findByTypeContainingIgnoreCase(String type);
	  
	    List<Event> findByDateBetween(LocalDateTime startDate, LocalDateTime endDate);
	    
	    List<Event> findByLocationContainingIgnoreCaseAndTypeContainingIgnoreCaseAndDateBetween(
	            String location, String type, LocalDateTime startDate, LocalDateTime endDate
	        );


}
