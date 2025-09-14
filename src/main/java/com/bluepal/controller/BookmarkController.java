package com.bluepal.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bluepal.model.Bookmark;
import com.bluepal.service.BookmarkService;

@RestController
@RequestMapping("/api/bookmarks")
@CrossOrigin(origins = "http://localhost:3000")
public class BookmarkController {

    @Autowired
    private BookmarkService bookmarkService;
    private static Logger logger =LoggerFactory.getLogger(BookmarkController.class);

    @PostMapping("/{userId}/{eventId}")
    public ResponseEntity<String> saveBookmark(@PathVariable Long userId, @PathVariable Long eventId) {
    	System.out.println("here passing the parameter:"+userId +"======="+eventId);
        bookmarkService.saveBookmark(userId, eventId);
        System.out.println("here passing the parameter:"+userId +"======="+eventId);
        return ResponseEntity.ok("Event bookmarked successfully!");
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<Bookmark>> getBookmarks(@PathVariable Long userId) {
        return ResponseEntity.ok(bookmarkService.getUserBookmarks(userId));
    }
    
    @DeleteMapping("/{userId}/{eventId}")
    public ResponseEntity<String> deleteBookmark(@PathVariable Long userId, @PathVariable Long eventId) {
        bookmarkService.deleteBookmark(userId, eventId);
        return ResponseEntity.ok("Bookmark removed successfully!");
    }
    
}

