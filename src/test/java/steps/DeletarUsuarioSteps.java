package steps;

import io.cucumber.java.pt.*;
import io.restassured.response.Response;
import support.UserClient;

import static org.hamcrest.Matchers.equalTo;

public class DeletarUsuarioSteps {

    Response response;
    Integer userId;

    @Dado("que existe um usuario de id {int}")
    public void queExisteUsuarioId(Integer id) {
        this.userId = id;
    }

    @Quando("eu envio uma requisição para deletar este usuário")
    public void euEnvioRequisiçãoDeletarUsuário() {
        response = UserClient.delele(userId);
    }

    @Então("o usuário deve ser deletado com sucesso")
    public void oUsuárioDeveDeletadoSucesso() {
        response.then()
                .statusCode(200)
                .body("isDeleted", equalTo(true))
                .body("id", equalTo(userId));
    }
}
