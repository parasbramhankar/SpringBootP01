package com.cfs.SpringBootP01;

import org.springframework.stereotype.Service;

@Service
public class PetrolEngine implements Engine {

    @Override
    public int start(){
        System.out.println("this is the petrol Engine");
        return 1;
    }

}
