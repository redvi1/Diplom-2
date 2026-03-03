package stellar.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class OrderClient {

    private final RequestSpecification spec;

    public OrderClient(RequestSpecification spec) {
        this.spec = spec;
    }

    @Step("Создание заказа без авторизации")
    public Response create(String body) {
        return spec.body(body).post("/api/orders");
    }

    @Step("Создание заказа с авторизацией")
    public Response createWithAuth(String body, String token) {
        return spec.header("Authorization", token).body(body).post("/api/orders");
    }
}