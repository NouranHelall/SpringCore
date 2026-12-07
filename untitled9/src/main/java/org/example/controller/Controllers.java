package org.example.controller;

import org.example.repo.Reposaitry;
import org.example.service.Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller

public class Controllers {


    Services services;
    @Autowired
    public Controllers(Services services){
        this.services = services;
        System.out.println("etb1");
    }

//    public Controllers(){
//        this.services = services;
//        System.out.println("etb2");
//    }

    public Controllers(Services services , Reposaitry reposaitry) {
        this.services = services;
        System.out.println("etb3");
    }

}
