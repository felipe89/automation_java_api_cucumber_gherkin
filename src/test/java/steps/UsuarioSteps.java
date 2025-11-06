package steps;

import io.cucumber.java.pt.*;
import io.restassured.response.Response;
import support.UserClient;
import support.UserPayload;

import static org.hamcrest.Matchers.notNullValue;

public class UsuarioSteps {

         private Response response;
         private String payload;

    @Dado("que eu tenha um payload de usuário valido")
    public void criarPayloadUsuario() {
        payload = UserPayload.novoUsuario("Felipe", "Trindade", 35);
    }

    @Quando("eu envio uma requisição para criar um usuário")
    public void enviarRequisicaoCriarUsuario(){
        response = UserClient.criarUsuario(payload);
    }

    @Então("o usuário deve ser criado com sucesso")
    public void validarCriacaoUsuario() {
        response.then()
                .statusCode(201)
                .body("id", notNullValue());
    }
}
