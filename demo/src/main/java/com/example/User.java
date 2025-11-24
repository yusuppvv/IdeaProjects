package com.example;

public class User {
    private String user_name;
    private String user_surname;
    private String user_email;
    private String user_password;

    public User(String user_name, String user_surname, String user_email, String user_password) {
        this.user_name = user_name;
        this.user_surname = user_surname;
        this.user_email = user_email;
        this.user_password = user_password;
    }
}
