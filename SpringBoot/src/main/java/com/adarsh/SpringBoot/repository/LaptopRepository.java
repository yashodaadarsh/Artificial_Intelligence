package com.adarsh.SpringBoot.repository;

import com.adarsh.SpringBoot.model.Laptop;
import org.springframework.stereotype.Repository;

@Repository
public class LaptopRepository {
    public void save(Laptop lap) {
        System.out.println("Laptop saved to the datebase");
    }
}
