package com.tejas.design_patterns.chain_of_responsibility.authentication;

public class CustomRequest {
    private String token;
    private String content;
    private String payload;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    @Override
    public String toString() {
        return "CustomRequest{" +
                "token='" + token + '\'' +
                ", content='" + content + '\'' +
                ", payload='" + payload + '\'' +
                '}';
    }
}
