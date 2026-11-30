package com.gl.validations;

public class GlobalValidations {
    public boolean checkEmail(String email) {
        return !email.contains("@");
    }
    public boolean checkPassword(String password) {
        return password.length() >= 5;
    }
    public boolean checkPasswordRepeat(String password) {
        return password.length() >= 5;
    }
}
