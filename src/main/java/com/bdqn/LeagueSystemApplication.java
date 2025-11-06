package com.bdqn;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.bdqn.mapper")
@SpringBootApplication
public class LeagueSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(LeagueSystemApplication.class, args);
    }

}
