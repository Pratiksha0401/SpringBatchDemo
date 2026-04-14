package com.springbatch.springBatch.service;

import com.springbatch.springBatch.entity.Employee;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class UserItemProcessor implements ItemProcessor<Employee, Employee> {

    @Override
    public Employee process(Employee user) {
        System.out.println("*********************");
        if (user == null) return null;

        // Trim
        user.setName(user.getName().trim());
        user.setEmail(user.getEmail().trim());

        // Validate
        if (user.getName().isEmpty() || !user.getEmail().contains("@")) {
            return null; // skip invalid
        }

        // Transform
        user.setName(user.getName().toUpperCase());

        // Derived field
        String domain = user.getEmail().split("@")[1];
        user.setDomain(domain);

        return user;
    }

}
