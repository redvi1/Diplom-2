package stellar.utils;

import java.util.List;

public class Body {

    public static String register(String email, String password, String name) {
        return "{"
                + "\"email\":\"" + email + "\","
                + "\"password\":\"" + password + "\","
                + "\"name\":" + (name == null ? "null" : "\"" + name + "\"")
                + "}";
    }

    public static String login(String email, String password) {
        return "{"
                + "\"email\":\"" + email + "\","
                + "\"password\":\"" + password + "\""
                + "}";
    }

    public static String orderWithOneIngredient(String ingredientId) {
        return "{\"ingredients\":[\"" + ingredientId + "\"]}";
    }

    public static String emptyOrder() {
        return "{\"ingredients\":[]}";
    }

    public static String orderWithWrongHash() {
        return "{\"ingredients\":[\"invalid_hash\"]}";
    }

    public static String order(List<String> ids) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\"ingredients\":[");
        for (int i = 0; i < ids.size(); i++) {
            sb.append("\"").append(ids.get(i)).append("\"");
            if (i < ids.size() - 1) sb.append(",");
        }
        sb.append("]}");
        return sb.toString();
    }
}