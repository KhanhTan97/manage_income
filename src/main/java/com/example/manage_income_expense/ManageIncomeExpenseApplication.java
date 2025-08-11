package com.example.manage_income_expense;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ManageIncomeExpenseApplication {

	public static void main(String[] args) {
		SpringApplication.run(ManageIncomeExpenseApplication.class, args);
	}

}
