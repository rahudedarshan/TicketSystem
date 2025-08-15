package com.example.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.example.DTO.MovieDTO;
import com.example.entity.Booking;
import com.example.feign.MovieClient;
import com.example.repository.BookingRepository;

@Service
public class BookingService {

	
    private BookingRepository repository;
    private MovieClient movieClient;
    
    private static final Logger logger = LoggerFactory.getLogger(BookingService.class);
    
    public BookingService(BookingRepository repository, MovieClient movieClient) {
    	logger.info("BookingService initialized with BookingRepository and MovieClient");
		this.repository = repository;
		this.movieClient = movieClient;
	}

    public Booking saveBooking(Booking booking) {
        return repository.save(booking);
    }

    public List<Booking> getBookingsByUser(String username) {
        return repository.findByUsername(username);
    }

    public MovieDTO getMovieDetails(Long movieId) {
        return movieClient.getMovieById(movieId);
    }
}

