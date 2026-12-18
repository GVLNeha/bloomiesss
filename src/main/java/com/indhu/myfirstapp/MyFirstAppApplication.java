package com.indhu.myfirstapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// ============================================================
//  THE STARTING POINT
//  Running this file starts the web server.
//  The port and other settings are in:
//    src/main/resources/application.properties
// ============================================================
@SpringBootApplication
public class MyFirstAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyFirstAppApplication.class, args);
    }
}
