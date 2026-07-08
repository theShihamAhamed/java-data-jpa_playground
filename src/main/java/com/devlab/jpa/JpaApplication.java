package com.devlab.jpa;

import com.devlab.jpa.models.Author;
import com.devlab.jpa.repositories.AuthorRepository;
import com.github.javafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class JpaApplication {

    public static void main(String[] args) {

        SpringApplication.run(JpaApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(
            AuthorRepository repository
    ) {
        return args -> {
                /*var author = Author.builder()
                        .id(1)
                        .firstName("malza")
                        .lastName("Bahtiya")
                        .age(20)
                        .email("malzabatiya@gmail.com")
                        .build();
                repository.save(author);*/
           /* Faker faker = new Faker();
            for (int i = 0; i < 50; i++) {
            }*/

            repository.updateAuthor(21, 1);
        };
    }

}
