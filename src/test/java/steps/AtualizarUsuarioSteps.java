package steps;

import io.cucumber.java.pt.*;
import io.restassured.response.Response;
import support.UserClient;
import support.UserPayload;
import static org.hamcrest.Matchers.equalTo;


public class AtualizarUsuarioSteps {

    Response response;
    String payload;

    @Dado("que possuo dados validos para atualização do usuário")
    public void quePossuoDadosValidosParaAtualizaçãoDoUsuário() {
        payload = UserPayload.atualizarUsuario("Carlos", "Silva", 30 );
    }

    @Quando("eu envio uma requisição para atualizar o usuário com o id {int}")
    public void euEnvioUmaRequisiçãoParaAtualizarUsuárioComId(Integer id) {
        response = UserClient.atualizarUsuario(id, payload);
    }

    @Entao("o usuário deve ser atualizado com sucesso")
    public void oUsuárioDeveSerAtualizadoSucesso() {
        response.then()
                .statusCode(200)
                .body("firstName", equalTo("Carlos"))
                .body("lastName", equalTo("Silva"))
                .body("age", equalTo( 30));
    }
}
