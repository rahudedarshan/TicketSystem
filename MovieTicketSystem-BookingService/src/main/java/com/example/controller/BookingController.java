package com.example.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.MovieDTO;
import com.example.entity.Booking;
import com.example.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
	
	public static final Logger logger = LoggerFactory.getLogger(BookingController.class);

	@Autowired
    private  BookingService service;
 

    @PostMapping("/book")
    public ResponseEntity<Booking> book(@RequestBody Booking booking) {
    	System.out.println("Booking request received: " + booking.toString());
 
    	Booking saved = service.saveBooking(booking);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping("/user/{username}")
    public ResponseEntity<List<Booking>> getByUser(@PathVariable String username) {
        return ResponseEntity.ok(service.getBookingsByUser(username));
    }

    @GetMapping("/movie/{movieId}")
    public ResponseEntity<MovieDTO> getMovieDetails(@PathVariable Long movieId) {
        return ResponseEntity.ok(service.getMovieDetails(movieId));
    }
}
