package com.decodelabs.gradecalc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GradeCalcApplication {

    public static void main(String[] args) {
        System.out.println("Starting DecodeLabs Enterprise Grade Calculator...");
        SpringApplication.run(GradeCalcApplication.class, args);
        System.out.println("System Online. GraphQL ready at http://localhost:8080/graphiql");
    }
}