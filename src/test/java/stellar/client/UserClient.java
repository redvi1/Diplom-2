package stellar.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class UserClient {

    private final RequestSpecification spec;

    public UserClient(RequestSpecification spec) {
        this.spec = spec;
    }

    @Step("Регистрация пользователя")
    public Response register(String body) {
        return spec.body(body).post("/api/auth/register");
    }

    @Step("Логин пользователя")
    public Response login(String body) {
        return spec.body(body).post("/api/auth/login");
    }

    @Step("Удаление пользователя")
    public Response delete(String token) {
        return spec.header("Authorization", token).delete("/api/auth/user");
    }
}