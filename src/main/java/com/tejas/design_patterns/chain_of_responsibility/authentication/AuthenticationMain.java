package com.tejas.design_patterns.chain_of_responsibility.authentication;

public class AuthenticationMain {

    public static void main(String[] args) {
        Authentication chain = new TokenAuthentication(new PayloadAuthentication(new ContentAuthentication(null)));

        CustomRequest customRequest = new CustomRequest();
        customRequest.setContent("This is content");
        customRequest.setToken("toke");
        customRequest.setPayload("This is a random payload");

        chain.authenticate(customRequest);
    }
}
