package com.bluepal.controller;

import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bluepal.model.Event;
import com.bluepal.service.EventService;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/event")
public class EventController {
	@Autowired
	private EventService eventService;
	
	@PostMapping("/admin")
	public ResponseEntity<String> createEvent(@RequestBody Event event) {
	    eventService.createEvent(event);
	    System.out.println("data is coming from fronted:"+event);
	    return new ResponseEntity<>("Event data has been successfully added.", HttpStatus.CREATED);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Event> updateEvent(@PathVariable Long id,@RequestBody Event event )
	{
		return ResponseEntity.ok(eventService.updateEvent(id, event));
	}
	
	@DeleteMapping("/admin/{id}")
	public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
		System.out.println("here id is passing:====>:"+id);
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }
	
	 @GetMapping("/show/event")
	    public ResponseEntity<List<Event>> getAllEvents() {
	        return ResponseEntity.ok(eventService.getAllEvents());
	    }
	 
//	 @GetMapping("/search")
//	    public ResponseEntity<List<Event>> searchEvents(
//	            @RequestParam(required = false) String location,
//	            @RequestParam(required = false) String type,
//	            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
//	            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate
//	    ) {
//	        return ResponseEntity.ok(eventService.searchEvents(location, type, startDate, endDate));
//	    }
	 
	 @GetMapping("/search")
	 public List<Event> searchEvents(
	     @RequestParam(required = false) String location,
	     @RequestParam(required = false) String type,
	     @RequestParam(required = false)
	     @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm") LocalDateTime startDate,
	     @RequestParam(required = false)
	     @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")LocalDateTime endDate
	 ) {
		 System.out.println("📌 Controller Received - location: " + location);
		    System.out.println("📌 Controller Received - type: " + type);
		    System.out.println("📌 Controller Received - startDate: " + startDate);
		    System.out.println("📌 Controller Received - endDate: " + endDate);

	     return eventService.searchEvents(location, type, startDate, endDate);
	 }
	}
 
