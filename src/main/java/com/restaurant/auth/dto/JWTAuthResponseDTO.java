package com.restaurant.auth.dto;

public class JWTAuthResponseDTO {
    private String accessToken;
    private String tokenType = "Bearer";

    public JWTAuthResponseDTO(String accessToken) { this.accessToken = accessToken; }
    public String getAccessToken() { return accessToken; }
    public void setAccessToken(String accessToken) { this.accessToken = accessToken; }
    public String getTokenType() { return tokenType; }
}
