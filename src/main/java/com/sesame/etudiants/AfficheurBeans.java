package com.sesame.etudiants;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class AfficheurBeans implements CommandLineRunner {

    private final ApplicationContext context;

    public AfficheurBeans(ApplicationContext context) {
        this.context = context;
    }

    @Override
    public void run(String... args) {

        System.out.println("===== BEANS ETUDIANTS =====");

        Arrays.stream(context.getBeanDefinitionNames())
                .filter(nom -> nom.toLowerCase().contains("etudiant"))
                .forEach(System.out::println);

        System.out.println("===========================");
    }
}