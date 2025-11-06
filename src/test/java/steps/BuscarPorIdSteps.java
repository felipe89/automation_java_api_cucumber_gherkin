package steps;

import io.cucumber.java.pt.*;
import io.restassured.response.Response;
import support.UserClient;

import static org.hamcrest.Matchers.equalTo;

public class BuscarPorIdSteps {

    private Response response;
    private String userID;

    @Dado("que possuo um usuário com o ID {string}")
    public void quePossuoUmUsuarioComOId(String id ) {
        this.userID = id;
    }

    @Quando("eu solicitar a busca deste usuário")
    public void euSolicitarABuscaDesteUsuario() {
        response = UserClient.getUserById(userID);
    }

    @Entao("o usuário deve ser retornado com sucesso")
    public void o_usuário_deve_ser_retornado_com_sucesso() {
        response.then().statusCode(200);
    }
    @Entao("o nome do usuário deve ser {string}")
    public void oNomeDoUsuarioDeveSer(String nomeEsperado) {
        response.then().body("firstName", equalTo(nomeEsperado));
    }
}
