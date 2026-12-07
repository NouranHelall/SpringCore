package org.example;

import org.example.controller.Controllers;
import org.example.repo.Reposaitry;
import org.example.service.Services;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.io.FilterOutputStream;


public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(APPConfig.class);
        Reposaitry reposaitry = context.getBean(Reposaitry.class);
//        Controllers controller = context.getBean(Controllers.class);
//        Services services = context.getBean(Services.class);
     //   Test test = context.getBean(Test.class);
//        System.out.println(controller);
//        System.out.println(services);
        System.out.println(reposaitry);
//        System.out.println(test);
    }
}