package support;

public class UserPayload {
    public static String user(String firstName, String lastName, Integer age) {
        return "{\n" +
                "  \"firstName\": \"" + firstName + "\",\n" +
                "  \"lastName\": \"" + lastName + "\",\n" +
                "  \"age\": " + age + "\n" +
                "}";
    }
}
