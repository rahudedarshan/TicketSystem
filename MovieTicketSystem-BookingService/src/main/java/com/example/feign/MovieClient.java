package com.example.feign;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.DTO.MovieDTO;


	@FeignClient(name = "movie-service")
	public interface MovieClient {
		
	    @GetMapping("movies/getMovieById/{id}")
	    MovieDTO getMovieById(@PathVariable Long id);
	}

