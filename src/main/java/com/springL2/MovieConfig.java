package com.springL2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MovieConfig 
{
	@Bean
	public Movie getMovie()
	{
		Movie m = new Movie("M001","The Firm", "Tom Cruise");
		return m;
	}

}
