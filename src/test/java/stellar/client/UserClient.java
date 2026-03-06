package stellar.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import io.restassured.RestAssured;
import static io.restassured.http.ContentType.JSON;

public class UserClient {

    private final RequestSpecification spec;

    public UserClient() {
        spec = RestAssured.given()
                .contentType(JSON);
    }

    @Step("Регистрация пользователя")
    public Response register(Object body) {
        return spec.body(body).post("/api/auth/register");
    }

    @Step("Логин пользователя")
    public Response login(Object body) {
        return spec.body(body).post("/api/auth/login");
    }

    @Step("Удаление пользователя")
    public Response delete(String token) {
        return spec.header("Authorization", token).delete("/api/auth/user");
    }
}