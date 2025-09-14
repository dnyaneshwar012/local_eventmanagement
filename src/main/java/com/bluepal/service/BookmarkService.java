package com.bluepal.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bluepal.model.Bookmark;
import com.bluepal.model.Event;
import com.bluepal.model.User;
import com.bluepal.repository.BookmarkRepository;
import com.bluepal.repository.EventRepository;
import com.bluepal.repository.UserRepository;

@Service
public class BookmarkService {
    
    @Autowired
    private BookmarkRepository bookmarkRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private EventRepository eventRepository;
    
    public Bookmark saveBookmark(Long userId, Long eventId) {
        if (bookmarkRepository.findByUserIdAndEventId(userId, eventId).isPresent()) {
        	System.out.println("here printed userId:"+userId);
            throw new RuntimeException("Event already bookmarked!");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));
       // Bookmark bookmark = new Bookmark();
        Bookmark bookmark = new Bookmark();
        bookmark.setBookmarkedAt(LocalDateTime.now());
        bookmark.setUser(user);
        bookmark.setEvent(event);

        return bookmarkRepository.save(bookmark);
    }

    public List<Bookmark> getUserBookmarks(Long userId) {
        return bookmarkRepository.findByUserId(userId);
    }

    public void deleteBookmark(Long userId, Long eventId) {
        Bookmark bookmark = bookmarkRepository.findByUserIdAndEventId(userId, eventId)
                .orElseThrow(() -> new RuntimeException("Bookmark not found"));
        bookmarkRepository.delete(bookmark);
    }
}
