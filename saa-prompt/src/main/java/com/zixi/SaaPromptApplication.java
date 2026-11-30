package com.zixi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SaaPromptApplication {
    public static void main(String[] args) {
        SpringApplication.run(SaaPromptApplication.class,args);
        System.out.println("+----------------------------------------------------+ ");
        System.out.println("启动状态：启动成功");
        System.out.println("+----------------------------------------------------+ ");
    }
}
