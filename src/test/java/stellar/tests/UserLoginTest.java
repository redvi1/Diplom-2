package stellar.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import stellar.client.UserClient;
import stellar.utils.Body;
import stellar.utils.RandomData;

import static org.junit.Assert.assertEquals;

public class UserLoginTest extends BaseApiTest {

    private UserClient userClient;

    private String email;
    private String password;
    private String token;

    @Before
    public void init() {
        userClient = new UserClient();

        email = RandomData.email();
        password = RandomData.password();

        Response r = userClient.register(Body.register(email, password, RandomData.name()));
        token = r.jsonPath().getString("accessToken");
    }

    @Test
    @DisplayName("Логин существующим пользователем (Код ответа: 200)")
    @Description("Проверяем только статус код")
    public void loginExisting_status200() {
        Response r = userClient.login(Body.login(email, password));
        assertEquals(200, r.statusCode());
    }

    @Test
    @DisplayName("Логин с неверным логином (Код ошибки: 401)")
    @Description("Неверный email, пароль корректный")
    public void loginWrongEmail_status401() {
        Response r = userClient.login(Body.login("wrong_" + email, password));
        assertEquals(401, r.statusCode());
    }

    @Test
    @DisplayName("Логин с неверным паролем (Код ошибки: 401)")
    @Description("Email корректный, пароль неверный")
    public void loginWrongPassword_status401() {
        Response r = userClient.login(Body.login(email, "wrong_" + password));
        assertEquals(401, r.statusCode());
    }

    @After
    public void cleanup() {
        if (token != null) {
            userClient.delete(token);
        }
    }
}