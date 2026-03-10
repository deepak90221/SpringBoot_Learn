package com.springexample.MyApp;

import org.springframework.context.ApplicationContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyAppApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(MyAppApplication.class, args);

        Dev dev = context.getBean(Dev.class);
        dev.build();
    }
}
