package data;

import net.datafaker.Faker;

import java.util.UUID;

public class TestDataGenerator {

    private static final Faker faker = new Faker();

    public static String getUserName() {
        return UUID.randomUUID().toString();
    }

    public static String getPassword() {
        return faker.credentials().password();
    }

    public static String getFirstName() {
        return faker.name().firstName();
    }

    public static String getLastName() {
        return faker.name().lastName();
    }

    public static String getEmail() {
        return faker.internet().emailAddress();
    }

    public static String getAuthor() {
        return faker.credentials().username();
    }

    public static Integer getYear() {
        return faker.timeAndDate().birthday().getYear();
    }

}
