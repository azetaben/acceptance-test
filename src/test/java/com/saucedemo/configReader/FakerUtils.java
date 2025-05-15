package com.saucedemo.configReader;

import com.github.javafaker.Faker;

public class FakerUtils {

    public Long generateRandomNumber() {
        Faker faker = new Faker();
        return faker.number().randomNumber(10, true);
    }

    public String generateRandomEmail() {
        Faker faker = new Faker();
        return faker.internet().emailAddress();
    }

    public String generateRandomPassword() {
        Faker faker = new Faker();
        return faker.internet().password();
    }

    public String generateRandomName() {
        Faker faker = new Faker();
        return faker.name().fullName();
    }
}
