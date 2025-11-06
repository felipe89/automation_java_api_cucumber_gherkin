package support;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserClient {

    private static final String BASE_URL =  "https://dummyjson.com/users";

    public static Response criarUsuario (String payload){
        RestAssured.baseURI = BASE_URL;
        return given()
                .contentType("application/json")
                .body(payload)
                .post("/add");
    }

    public static Response getUserById (String id){
        RestAssured.baseURI = BASE_URL;
        return given()
                .when()
                .get("/" + id);
    }

    public static Response atualizarUsuario(Integer id, String payload){
        RestAssured.baseURI = BASE_URL;
        return given()
                .contentType("application/json")
                .body(payload)
                .put("/" + id);
    }

    public static Response delele(Integer id){
        RestAssured.baseURI = BASE_URL;
        return given()
                .when()
                .delete("/" + id);
    }
}
