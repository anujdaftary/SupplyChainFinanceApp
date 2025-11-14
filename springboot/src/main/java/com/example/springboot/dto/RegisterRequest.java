package com.example.springboot.dto;

import lombok.Data;

@Data
public class RegisterRequest {

    private String name;
    private String email;
    private String password;
    private String role; // SUPPLIER, BUYER, FINANCIER, ADMIN
}
