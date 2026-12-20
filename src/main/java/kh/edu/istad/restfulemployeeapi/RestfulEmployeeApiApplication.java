package kh.edu.istad.restfulemployeeapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class RestfulEmployeeApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(RestfulEmployeeApiApplication.class, args);
    }

}
