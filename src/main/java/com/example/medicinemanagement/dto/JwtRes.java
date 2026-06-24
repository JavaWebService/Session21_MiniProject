package com.example.medicinemanagement.dto;

public class JwtRes {
    private String fullName;
    private String accessToken;
    private String refreshToken;
    private String role;

    public JwtRes() {
    }

    public JwtRes(String fullName, String accessToken, String refreshToken, String role) {
        this.fullName = fullName;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.role = role;
    }

    public String getFullName() {
        return fullName;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public String getRole() {
        return role;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
