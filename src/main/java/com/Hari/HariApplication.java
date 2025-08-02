package com.Hari;

import com.Hari.Dao.MarkDao;
import com.Hari.Entity.Mark;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class HariApplication {

	public static void main(String[] args) {

		SpringApplication.run(HariApplication.class, args);
	}
	@Bean
	public CommandLineRunner commandLineRunner(MarkDao markDao){
		return runner ->{
			createMark(markDao);
		};
	}
	public void createMark(MarkDao markDao){
		Mark e1=new Mark("hari",20);
		markDao.save(e1);
		System.out.println(e1.getId());
	}

}
