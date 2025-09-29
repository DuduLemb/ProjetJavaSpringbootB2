package com.example.sante;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@ComponentScan("Controlllers")
@EnableJpaRepositories("Repository")
@EntityScan("Entity")


@SpringBootApplication
public class SanteApplication {

    public static void main(String[] args) {
        SpringApplication.run(SanteApplication.class, args);
    }

}
