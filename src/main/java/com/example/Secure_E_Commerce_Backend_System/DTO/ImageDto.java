package com.example.Secure_E_Commerce_Backend_System.DTO;


import lombok.Data;

@Data
public class ImageDto {
    private Long id;
    private String fileName;
    public String downloadUrl;
}
