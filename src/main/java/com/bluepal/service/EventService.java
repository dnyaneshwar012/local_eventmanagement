package com.bluepal.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bluepal.model.Event;
import com.bluepal.repository.EventRepository;

@Service
public class EventService {
	@Autowired
	private EventRepository eventRepository;
	
	public Event createEvent(Event event) {
        return eventRepository.save(event);
    }
	
	
	public Event updateEvent(Long id, Event eventDetails)
	{
		Event event=eventRepository.findById(id).orElseThrow(()->new RuntimeException("Event not found"));
		event.setTitle(eventDetails.getTitle());
		event.setDescription(eventDetails.getDescription());
		event.setDate(eventDetails.getDate());
		event.setLocation(eventDetails.getLocation());
		event.setType(eventDetails.getType());
		event.setImageUrl(eventDetails.getImageUrl());
		event.setTicketPrice(eventDetails.getTicketPrice());
		return eventRepository.save(event);
		
	}
	
	 public void deleteEvent(Long id) {
	        eventRepository.deleteById(id);
	        System.out.println("id is deleted successfully....");
	    }
	 
	public List<Event> getAllEvents() {
		return eventRepository.findAll();
	}
	
//	 public List<Event> searchEvents(String location, String type, LocalDateTime startDate, LocalDateTime endDate) {
//	        if (location != null) {
//	            return eventRepository.findByLocationContainingIgnoreCase(location);
//	        } else if (type != null) {
//	            return eventRepository.findByTypeContainingIgnoreCase(type);
//	        } else if (startDate != null && endDate != null) {
//	            return eventRepository.findByDateBetween(startDate, endDate);
//	        } else {
//	            return eventRepository.findAll();
//	        }
//	    }
//	}
	
	public List<Event> searchEvents(String location, String type, LocalDateTime startDate, LocalDateTime endDate) {
	    if (location != null && type != null && startDate != null && endDate != null) {
	        return eventRepository.findByLocationContainingIgnoreCaseAndTypeContainingIgnoreCaseAndDateBetween(location, type, startDate, endDate);
	    } else if (startDate != null && endDate != null) {
	        return eventRepository.findByDateBetween(startDate, endDate);
	    } else if (location != null) {
	        return eventRepository.findByLocationContainingIgnoreCase(location);
	    } else if (type != null) {
	        return eventRepository.findByTypeContainingIgnoreCase(type);
	    } else {
	        return eventRepository.findAll();
	    }
	}

}


