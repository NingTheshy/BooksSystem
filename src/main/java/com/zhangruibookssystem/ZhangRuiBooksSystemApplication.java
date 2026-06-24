package com.zhangruibookssystem;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
// @MapperScan("com.zhangruibookssystem.mapper")
public class ZhangRuiBooksSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(ZhangRuiBooksSystemApplication.class, args);
	}

}
