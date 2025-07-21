package com.adarsh.SpringBoot.service;

import com.adarsh.SpringBoot.model.Laptop;
import com.adarsh.SpringBoot.repository.LaptopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LaptopService {

    @Autowired
    private LaptopRepository repo;

    public void addLaptop(Laptop lap) {
        repo.save(lap);
    }
    boolean isGoodForProg( Laptop lap ){
        return true;
    }
}
