package stellar.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import io.restassured.RestAssured;
import static io.restassured.http.ContentType.JSON;

public class OrderClient {

    private final RequestSpecification spec;

    public OrderClient() {
        spec = RestAssured.given()
                .contentType(JSON);
    }

    @Step("Создание заказа без авторизации")
    public Response create(Object body) {
        return spec.body(body).post("/api/orders");
    }

    @Step("Создание заказа с авторизацией")
    public Response createWithAuth(Object body, String token) {
        return spec.header("Authorization", token).body(body).post("/api/orders");
    }
}