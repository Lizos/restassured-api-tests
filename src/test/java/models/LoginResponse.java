package models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LoginResponse {
    private String username;
    private String accessToken;

    public String getUsername() {
        return username;
    }

    public String getAccessToken() {
        return accessToken;
    }
}

