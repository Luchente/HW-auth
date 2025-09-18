package ru.netology.auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.auth.model.Authorities;
import ru.netology.auth.model.User;
import ru.netology.auth.service.AuthorizationService;
import ru.netology.auth.web.FromQuery;

import java.util.List;


@RestController
public class AuthorizationController {

    private final AuthorizationService service;

    public AuthorizationController(AuthorizationService service) {
        this.service = service;
    }

    @GetMapping("/authorize")
    public List<Authorities> getAuthorities(@FromQuery User user) {
        return service.getAuthorities(user);
    }
}