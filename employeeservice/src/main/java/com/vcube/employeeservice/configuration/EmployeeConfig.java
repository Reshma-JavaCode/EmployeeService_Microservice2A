package com.vcube.employeeservice.configuration;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
//sir, for ModelMapper can we use @Component instead of @Configuration and @Bean?
import org.springframework.web.reactive.function.client.WebClient;

/*
 @Component
public class EmployeeConfig extends ModelMapper {
}
*/
//     OR

@Configuration
public class EmployeeConfig {
	
	//ModelMapper
	@Bean
	ModelMapper getModelMapper()
	{
		return new ModelMapper();
	}
	
	//RestTemplate Bean creation
	/*@Bean
	RestTemplate getRestTemplate()
	{
		return new RestTemplate();
	}*/
	
	//WebClient
	@Bean
	WebClient getWebClient()
	{
		return  WebClient.builder().baseUrl("http://localhost:8888").build();
	}

}
