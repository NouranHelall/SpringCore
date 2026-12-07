package org.example.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class Reposaitry {
@Autowired
    public Reposaitry() {
        System.out.println("ashtghl");

    }
    public Reposaitry(String name){
        System.out.println("msh hyshtghl");
    }
}