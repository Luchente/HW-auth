package ru.netology.auth.service;


import org.springframework.stereotype.Service;
import ru.netology.auth.exception.InvalidCredentials;
import ru.netology.auth.exception.UnauthorizedUser;
import ru.netology.auth.model.Authorities;
import ru.netology.auth.model.User;
import ru.netology.auth.repo.UserRepository;

import java.util.List;

@Service
public class AuthorizationService {

    private final UserRepository userRepository;

    public AuthorizationService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<Authorities> getAuthorities(User user) {
        if (user == null || isBlank(user.getUser()) || isBlank(user.getPassword())) {
            throw new InvalidCredentials("User name or password is empty");
        }
        List<Authorities> auth = userRepository.getUserAuthorities(user.getUser(), user.getPassword());
        if (auth == null || auth.isEmpty()) {
            throw new UnauthorizedUser("Unknown user " + user.getUser());
        }
        return auth;
    }

    private boolean isBlank(String s) { return s == null || s.isBlank(); }
}
