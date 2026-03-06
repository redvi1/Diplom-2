package stellar.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import stellar.client.OrderClient;
import stellar.client.UserClient;
import stellar.utils.Body;
import stellar.utils.IngredientHelper;
import stellar.utils.RandomData;

import static org.junit.Assert.*;

public class OrderCreateTest extends BaseApiTest {

    private UserClient userClient;
    private OrderClient orderClient;

    private String email;
    private String password;
    private String token;

    @Before
    public void init() {
        userClient = new UserClient();
        orderClient = new OrderClient();

        email = RandomData.email();
        password = RandomData.password();

        Response r = userClient.register(Body.register(email, password, RandomData.name()));
        token = r.jsonPath().getString("accessToken");
    }



    @Test
    @DisplayName("Создание заказа с авторизацией (Код ответа: 200)")
    @Description("Берем валидный ингредиент и создаем заказ с токеном. Проверяем статус")
    public void createOrderWithAuthStatus200() {
        String id = IngredientHelper.getFirstId(spec);
        Response r = orderClient.createWithAuth(Body.orderWithOneIngredient(id), token);

        assertEquals(200, r.statusCode());
    }

    @Test
    @DisplayName("Создание заказа без авторизации (Код ответа: 200)")
    @Description("Берем валидный ингредиент и создаем заказ без токена. Проверяем статус")
    public void createOrderWithoutAuthStatus200() {
        String id = IngredientHelper.getFirstId(spec);
        Response r = orderClient.create(Body.orderWithOneIngredient(id));

        assertEquals(200, r.statusCode());
    }

    @Test
    @DisplayName("Создание заказа без ингредиентов (Код ответа: 400)")
    @Description("Отправляем пустой список ингредиентов. Проверяем статус")
    public void createOrderWithoutIngredientsStatus400() {
        Response r = orderClient.create(Body.emptyOrder());
        assertEquals(400, r.statusCode());
        assertFalse(r.jsonPath().getBoolean("success"));
        assertEquals("Ingredient ids must be provided", r.jsonPath().getString("message"));
    }

    @Test
    @DisplayName("Создание заказа с неверным хешем (Код ответа: 500)")
    @Description("Отправляем неверный id ингредиента. Проверяем статус")
    public void createOrderWithWrongHashStatus500() {
        Response r = orderClient.create(Body.orderWithWrongHash());
        assertEquals(500, r.statusCode());
    }

    @After
    public void cleanup() {
        if (token == null && email != null && password != null) {
            Response login = userClient.login(Body.login(email, password));
            token = login.jsonPath().getString("accessToken");
        }
        if (token != null) {
            userClient.delete(token);
        }
    }
}