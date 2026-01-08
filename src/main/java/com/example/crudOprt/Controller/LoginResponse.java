package com.example.crudOprt.Controller;

public class LoginResponse {
    String token;
    String type="Bearer";

    public LoginResponse(String token, String type) {
        this.token = token;
        this.type = type;
    }

    public LoginResponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
