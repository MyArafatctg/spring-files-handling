package com.arafat.filehandling;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class FileHandlingApplication {

    public static void main(String[] args) {
        SpringApplication.run(FileHandlingApplication.class, args);
    }

}
