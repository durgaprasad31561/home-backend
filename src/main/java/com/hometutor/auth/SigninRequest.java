package com.hometutor.auth;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class SigninRequest {
    private String email;
    private String password;

    // Explicit getters
    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    // Explicit setters
    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}