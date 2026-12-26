package data;

import models.clubs.request.CreateClubRequestModel;
import models.clubs.request.CreateClubReviewRequestModel;
import net.datafaker.Faker;

import java.util.UUID;

import static data.TestData.description;
import static data.TestData.telegramUrl;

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
        return faker.book().author();
    }

    public static String getTitle() {
        return faker.book().title();
    }

    public static String getReview() {
        return faker.lorem().sentence();
    }

    public static Integer getAssessment() {
        return faker.number().numberBetween(1, 5);
    }

    public static Integer getPages() {
        return faker.number().numberBetween(1, 1000);
    }

    public static Integer getYear() {
        return faker.timeAndDate().birthday().getYear();
    }

    public static CreateClubRequestModel getBoockClub() {
        return new CreateClubRequestModel(
                getAuthor(),
                getTitle(),
                getYear(),
                description,
                telegramUrl
        );
    }

    public static CreateClubReviewRequestModel getReviewForClub() {
        return new CreateClubReviewRequestModel(
                null,
                getReview(),
                getAssessment(),
                getPages()
        );
    }
}
