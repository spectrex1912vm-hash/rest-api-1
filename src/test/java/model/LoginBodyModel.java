package model;

public class LoginBodyModel {

    //    "{ \"email\": \"eve.holt@reqres.in\", \"password\": \"cityslicka\" }";
    String email, password;

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }
}
