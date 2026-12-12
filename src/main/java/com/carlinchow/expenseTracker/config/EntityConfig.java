package com.carlinchow.expenseTracker.config;

import com.carlinchow.expenseTracker.authentication.AuthenticationService;
import com.carlinchow.expenseTracker.authentication.RegisterRequest;
import com.carlinchow.expenseTracker.category.CategoryRepository;
import com.carlinchow.expenseTracker.transaction.Expense.ExpenseRepository;
import com.carlinchow.expenseTracker.transaction.Income.IncomeRepository;
import com.carlinchow.expenseTracker.user.UserEntity;
import com.carlinchow.expenseTracker.user.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class EntityConfig {
    @Bean
    CommandLineRunner populateTables(
            UserRepository userRepository,
            CategoryRepository categoryRepository,
            IncomeRepository incomeRepository,
            ExpenseRepository expenseRepository,
            AuthenticationService authenticationService
    ){
        return args -> {
            PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
            // create users
            var admin = UserEntity.builder()
                            .email("admin@gmail.com")
                            .password(passwordEncoder.encode("admin"))
                            .role(UserEntity.Role.ADMIN)
                            .build();
            var johnReg = RegisterRequest.builder()
                        .email("johnlam@gmail.com")
                        .password("mypants")
                        .build();
            var amyReg = RegisterRequest.builder()
                        .email("amychow@gmail.com")
                        .password("mypants")
                        .build();
            var markReg = RegisterRequest.builder()
                        .email("markjones@gmail.com")
                        .password("mypants")
                        .build();
            userRepository.save(admin);
            authenticationService.register(johnReg);
            authenticationService.register(amyReg);
            authenticationService.register(markReg);

            // create categories
//            DefaultCategory shopping = new DefaultCategory("shopping");
//            DefaultCategory foodAndDining = new DefaultCategory("food & dining");
//            DefaultCategory autoAndTransport = new DefaultCategory("auto & transport");
//            DefaultCategory billsAndUtility = new DefaultCategory("bills & utility");
//            defaultCategoryRepository.saveAll(List.of(shopping, foodAndDining,autoAndTransport, billsAndUtility));
//            User amy = userRepository.findByEmail("amychow@gmail.com").orElseThrow();
//            User john = userRepository.findByEmail("johnlam@gmail.com").orElseThrow();
//            CustomCategory pet = new CustomCategory("pet", john);
//            CustomCategory beauty = new CustomCategory("beauty", amy);
//            customCategoryRepository.saveAll(List.of(pet, beauty));
//
//            List<DefaultCategory> defaultCategories = defaultCategoryRepository.findAll();
            // create transactions
//            var johnRent = Expense.builder()
//                                    .date(LocalDate.now())
//                                    .amount(1250f)
//                                    .description("rent payment for september")
//                                    .category(defaultCategories.get(3))
//                                    .user(john)
//                                    .build();
//            var johnLululemon = Expense.builder()
//                    .date(LocalDate.of(2023, Month.DECEMBER, 25))
//                    .amount(100.20f)
//                    .description("Lululemon ABC Joggers")
//                    .category(defaultCategories.get(0))
//                    .user(john)
//                    .build();
//            var johnChristmasBonus = Income.builder()
//                    .date(LocalDate.of(2023, Month.DECEMBER, 23))
//                    .amount(3000f)
//                    .description("bonus from work")
//                    .user(john)
//                    .build();
//            expenseRepository.saveAll(List.of(johnRent, johnLululemon));
//            incomeRepository.save(johnChristmasBonus);
        };
    }
}
