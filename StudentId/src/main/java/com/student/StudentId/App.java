package com.student.StudentId;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages= {"com.student.StudentId","model","studentapi"})
public class App {
    public static void main(String[] args) {
       SpringApplication.run(App.class, args);
    }
}
