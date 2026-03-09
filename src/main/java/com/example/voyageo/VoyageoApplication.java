package com.example.voyageo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class VoyageoApplication {

	private static final Logger logger = LoggerFactory.getLogger(VoyageoApplication.class);

	public static void main(String[] args) {

		SpringApplication app = new SpringApplication(VoyageoApplication.class);
		Environment env = app.run(args).getEnvironment();

		String port = env.getProperty("server.port", "8080");

		logger.info("""
                -----------------------------------------
                Voyageo backend started
                http://localhost:{}
                -----------------------------------------
                """, port);
	}
}