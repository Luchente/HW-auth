package ru.netology.auth.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class User {

    @NotBlank(message = "User must not be blank")
    @Size(min = 3, max = 32, message = "User length must be 3..32")
    @Pattern(regexp = "^[A-Za-z0-9._-]+$", message = "User contains invalid characters")
    private String user;

    @NotBlank(message = "Password must not be blank")
    @Size(min = 5, max = 64, message = "Password length must be 5..64")
    private String password;

    public User() { }

    public User(String user, String password) {
        this.user = user;
        this.password = password;
    }

    public String getUser() { return user; }
    public void setUser(String user) { this.user = user; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}