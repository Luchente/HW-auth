package ru.netology.auth.repo;

import org.springframework.stereotype.Repository;
import ru.netology.auth.model.Authorities;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Repository
public class UserRepository {

    // Демоданные: логины → пароли
    private final Map<String, String> users = Map.of(
            "alice", "qwerty",
            "bob",   "12345"
    );

    // Разрешения для логинов
    private final Map<String, List<Authorities>> grants = Map.of(
            "alice", List.of(Authorities.READ, Authorities.WRITE),
            "bob",   List.of(Authorities.READ)
    );

    /**
     * Возвращает список прав, если пара (user, password) валидна.
     * Иначе — пустой список.
     */
    public List<Authorities> getUserAuthorities(String user, String password) {
        if (user == null || password == null) return Collections.emptyList();
        String stored = users.get(user);
        if (stored == null || !stored.equals(password)) return Collections.emptyList();
        return grants.getOrDefault(user, Collections.emptyList());
    }
}
