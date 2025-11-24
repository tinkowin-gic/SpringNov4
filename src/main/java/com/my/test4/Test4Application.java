package com.my.test4;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.my.test4.model.Item;
import com.my.test4.repository.ItemRepository;

@SpringBootApplication
public class Test4Application {

	public static void main(String[] args) {
		SpringApplication.run(Test4Application.class, args);
	}

	 @Bean
    CommandLineRunner runner(ItemRepository repo) {
        return args -> {
            for (int i = 1; i <= 50; i++) {
                repo.save(new Item("Item " + i));
            }
        };
    }

}
