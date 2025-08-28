package com.codelauncher.todoapp.security.dto;

import jakarta.validation.constraints.NotNull;

public class RegisterRequest {

    @NotNull(message = "El campo email no puede estar vacio")
    private String email;

    @NotNull(message = "El campo password no puede estar vacio")
    private String password;

    public RegisterRequest() {}

    public RegisterRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
