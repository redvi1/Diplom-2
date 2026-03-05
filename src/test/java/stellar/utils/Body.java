package stellar.utils;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class Body {

    public static Map<String, Object> register(String email, String password, String name) {
        Map<String, Object> body = new HashMap<>();
        if (email != null) body.put("email", email);
        if (password != null) body.put("password", password);
        if (name != null) body.put("name", name);
        return body;
    }

    public static Map<String, Object> login(String email, String password) {
        Map<String, Object> body = new HashMap<>();
        if (email != null) body.put("email", email);
        if (password != null) body.put("password", password);
        return body;
    }

    public static Map<String, Object> orderWithIngredients(List<String> ids) {
        Map<String, Object> body = new HashMap<>();
        body.put("ingredients", ids);
        return body;
    }

    public static Map<String, Object> orderWithOneIngredient(String id) {
        return orderWithIngredients(List.of(id));
    }

    public static Map<String, Object> orderWithWrongHash() {
        return orderWithIngredients(List.of("12345"));
    }

    public static Map<String, Object> emptyOrder() {
        Map<String, Object> body = new HashMap<>();
        body.put("ingredients", List.of());
        return body;
    }
}