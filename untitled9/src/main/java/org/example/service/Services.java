package org.example.service;

import org.example.MyService;
import org.example.repo.Reposaitry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;

@Service
public class Services {

    Reposaitry reposaitry;
    @Autowired
    public Services(Reposaitry reposaitry) {
        this.reposaitry = reposaitry;
        System.out.println("Good Job");
    }

    public Services(Reposaitry reposaitry , Controller controller){
        this.reposaitry = reposaitry;
        System.out.println("La");

    }
}