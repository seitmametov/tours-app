package com.devbaktiyarov.tours_app;

import com.devbaktiyarov.tours_app.properties.MinioProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(MinioProperties.class)
public class ToursAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(ToursAppApplication.class, args);
	}

}
