package com.example.demo.dto.request;

import java.io.Serializable;

public class UserRequestDTO implements Serializable {
    private  String firstName;
    private  String lastName;
    private  String phone;
    private  String email;

    public UserRequestDTO(String firstName, String lastName, String email, String phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }
}
