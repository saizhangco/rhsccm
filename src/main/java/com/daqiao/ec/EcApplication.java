package com.daqiao.ec;

import com.daqiao.ec.config.SystemEnv;
//import com.daqiao.ec.repo.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class EcApplication implements ApplicationRunner {

    public static void main(String[] args) {
        SpringApplication.run(EcApplication.class, args);
    }

//    @Autowired
//    private ProductRepository productRepository;

    @Autowired
    private SystemEnv systemEnv;

    @Override
    public void run(ApplicationArguments args) throws Exception {

    }
}
