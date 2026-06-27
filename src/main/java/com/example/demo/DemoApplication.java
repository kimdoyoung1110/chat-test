package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	private static final Logger logger = LoggerFactory.getLogger(DemoApplication.class);

	/* @SpringBootApplication
	 * 해당 클래스가 설정 파일임
	 * 의존성 자동 설정
	 * 패키지 안 어노테이션 자동 스캔
	 * */
	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(CustomerRepository repository) {
		return (args) -> {
			repository.save(new Customer("Jack", "Bauer"));
			repository.save(new Customer("Kim", "Bauer"));
			repository.save(new Customer("David", "Palmer"));

			logger.info("전체 조회:");
			repository.findAll().forEach(c -> logger.info(c.toString()));

			logger.info("firstName으로 조회:");
			repository.findByFirstName("Jack").forEach(c -> logger.info(c.toString()));
		};
	}
}
