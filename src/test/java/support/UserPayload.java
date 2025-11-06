package support;

public class UserPayload {
    public static String novoUsuario(String firstName, String lastName, Integer age) {
        return "{\n" +
                "  \"firstName\": \"" + firstName + "\",\n" +
                "  \"lastName\": \"" + lastName + "\",\n" +
                "  \"age\": " + age + "\n" +
                "}";
    }

    public static String atualizarUsuario(String firstName, String lastName, Integer age){
        return "{\n" +
                "  \"firstName\": \"" + firstName + "\",\n" +
                "  \"lastName\": \"" + lastName + "\",\n" +
                "  \"age\": " + age + "\n" +
                "}";
    }
}
