package testdata;

import net.datafaker.Faker;

public class DataGenerator {

    private final Faker faker = new Faker();

    public String generateCity() {
        return faker.address().city();
    }

    public String generateAddress() {
        return faker.address().fullAddress();
    }
}
