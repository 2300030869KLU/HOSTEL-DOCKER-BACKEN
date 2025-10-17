package com.klef.sdp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoSpringbootApplication {

    private final DemoController demoController;

    DemoSpringbootApplication(DemoController demoController) {
        this.demoController = demoController;
    }

	public static void main(String[] args) {
		SpringApplication.run(DemoSpringbootApplication.class, args);
		System.out.println("Project running successfully");
	}

}
