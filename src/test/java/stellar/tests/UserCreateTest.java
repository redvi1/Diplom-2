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

import static org.junit.Assert.*;

public class UserCreateTest extends BaseApiTest {

    private UserClient userClient;

    private String email;
    private String password;
    private String token;

    @Before
    public void init() {
        userClient = new UserClient();
    }

    @Test
    @DisplayName("Создание уникального пользователя (Код ответа: 200)")
    @Description("Проверяем только статус код")
    public void createUniqueUserStatus200() {
        email = RandomData.email();
        password = RandomData.password();

        Response r = userClient.register(Body.register(email, password, RandomData.name()));

        token = r.jsonPath().getString("accessToken");
        assertEquals(200, r.statusCode());

    }

    @Test
    @DisplayName("Создание существующего пользователя (403 ошибка)")
    @Description("Повторная регистрация того же пользователя возвращает 403")
    public void createExistingUserStatus403() {
        email = RandomData.email();
        password = RandomData.password();

        Response first = userClient.register(Body.register(email, password, RandomData.name()));
        token = first.jsonPath().getString("accessToken");

        Response second = userClient.register(Body.register(email, password, RandomData.name()));

        assertEquals(403, second.statusCode());
        assertFalse(second.jsonPath().getBoolean("success"));
        assertEquals(
                "User already exists",
                second.jsonPath().getString("message"));
    }

    @Test
    @DisplayName("Создание пользователя без name (403 ошибка)")
    @Description("Не заполняем обязательное поле name и проверяем статус")
    public void createUserWithoutNameStatus403() {
        email = RandomData.email();
        password = RandomData.password();

        Response r = userClient.register(Body.register(email, password, null));

        assertEquals(403, r.statusCode());
        assertFalse(r.jsonPath().getBoolean("success"));
        assertEquals(
                "Email, password and name are required fields",
                r.jsonPath().getString("message")
        );
    }

    @Test
    @DisplayName("Создание пользователя без email (403 ошибка)")
    @Description("Не заполняем обязательное поле email и проверяем статус")
    public void createUserWithoutEmailStatus403() {
        password = RandomData.password();

        Response r = userClient.register(Body.register(null, password, RandomData.name()));

        assertEquals(403, r.statusCode());
        assertFalse(r.jsonPath().getBoolean("success"));
        assertEquals(
                "Email, password and name are required fields",
                r.jsonPath().getString("message")
        );
    }

    @Test
    @DisplayName("Создание пользователя без password (403 ошибка)")
    @Description("Не заполняем обязательное поле password и проверяем статус")
    public void createUserWithoutPasswordStatus403() {
        email = RandomData.email();

        Response r = userClient.register(Body.register(email, null, RandomData.name()));

        assertEquals(403, r.statusCode());
        assertFalse(r.jsonPath().getBoolean("success"));
        assertEquals(
                "Email, password and name are required fields",
                r.jsonPath().getString("message")
        );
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