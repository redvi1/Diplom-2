package stellar.utils;

import java.util.List;

public class Body {

    public static RegisterRequest register(String email, String password, String name) {
        return new RegisterRequest(email, password, name);
    }

    public static LoginRequest login(String email, String password) {
        return new LoginRequest(email, password);
    }

    public static OrderRequest orderWithIngredients(List<String> ids) {
        return new OrderRequest(ids);
    }

    public static OrderRequest orderWithOneIngredient(String id) {
        return new OrderRequest(List.of(id));
    }

    public static OrderRequest orderWithWrongHash() {
        return new OrderRequest(List.of("12345"));
    }

    public static OrderRequest emptyOrder() {
        return new OrderRequest(List.of());
    }
}