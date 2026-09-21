package com.klef.ms.sdp.APIGateway;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class APIGatewayApplication {

    public static void main(String[] args) {

        SpringApplication.run(
                APIGatewayApplication.class,
                args
        );

        System.out.println(
                "CivicVote API Gateway is running...!!!"
        );
    }
}
