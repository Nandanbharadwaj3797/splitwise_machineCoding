package com.example.splitwise.seeders;


import com.example.splitwise.models.User;
import com.example.splitwise.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class UserDataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;

    @Override
    public void run(String ...args) {

        if(userRepository.count() == 0) {
            System.out.println("Seeding user data...");

            List<User> users = List.of(
                    User.builder().name("Alice").phone("9998887770").password("alice123").build(),
                    User.builder().name("Bob").phone("9998887771").password("bob123").build(),
                    User.builder().name("Charlie").phone("9998887772").password("charlie123").build(),
                    User.builder().name("David").phone("9998887773").password("david123").build()
            );

            userRepository.saveAll(users);
            System.out.println("✅ User data seeded successfully.");
        } else {
            System.out.println("User data already seeded.");
        }
    }
}
