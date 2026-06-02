package com.zih.ai.agntsapp;

import com.vaadin.flow.component.page.AppShellConfigurator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AiAgntsAppApplication implements AppShellConfigurator {

    public static void main(String[] args) {
        SpringApplication.run(AiAgntsAppApplication.class, args);
    }

}
