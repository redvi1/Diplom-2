package stellar.utils;

import io.restassured.specification.RequestSpecification;

import java.util.List;

public class IngredientHelper {

    public static String getFirstId(RequestSpecification spec) {
        List<String> ids = spec
                .get("/api/ingredients")
                .then()
                .extract()
                .jsonPath()
                .getList("data._id");

        return ids.get(0);
    }
}