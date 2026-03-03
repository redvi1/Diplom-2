package stellar.utils;

import java.util.UUID;

public class RandomData {

    public static String email() {
        return "qa_" + UUID.randomUUID() + "@mail.com";
    }

    public static String password() {
        return "pass" + UUID.randomUUID().toString().substring(0, 6);
    }

    public static String name() {
        return "User" + UUID.randomUUID().toString().substring(0, 5);
    }
}