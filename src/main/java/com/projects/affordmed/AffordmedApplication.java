package com.projects.affordmed;

import com.projects.affordmed.logging.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AffordmedApplication {

    public static void main(String[] args) {
        Logger.log(
                "backend",
                "info",
                "controller",
                "Application started"
        );
        SpringApplication.run(AffordmedApplication.class, args);
    }

}
