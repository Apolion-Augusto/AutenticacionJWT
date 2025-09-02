package com.miempresa.authjwt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.miempresa.authjwt")
public class AuthjwtApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuthjwtApplication.class, args);
    }

}
