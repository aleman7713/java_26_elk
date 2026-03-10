package ru.aleman.java_26_elk;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class Java26ElkApplication {

	private static final Logger log = LogManager.getLogger(Java26ElkApplication.class);

	public static void main(String[] args) {
		log.info("Before Start");
		SpringApplication.run(Java26ElkApplication.class, args);
		log.info("After Start");
	}

	@GetMapping("/")
	public String getRoot() throws Exception {
		System.out.println("Вызов - getRoot");
		log.info("log.info: Вызов - getRoot");
		// throw new Exception("ERROR !!!");
		return "Hi!";
	}

}
