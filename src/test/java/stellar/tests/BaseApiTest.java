package stellar.tests;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.junit.Before;

import static io.restassured.RestAssured.given;

public class BaseApiTest {

    protected RequestSpecification spec;

    @Before
    public void setup() {
        RestAssured.baseURI = "https://stellarburgers.education-services.ru";

        spec = given()
                .header("Content-Type", "application/json")
                .filter(new AllureRestAssured());
    }
}