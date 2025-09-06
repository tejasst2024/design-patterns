package com.tejas.design_patterns.chain_of_responsibility.authentication;

public class ContentAuthentication extends Authentication {
    ContentAuthentication(Authentication authentication) {
        super(authentication);
    }

    @Override
    public void authenticate(CustomRequest customRequest) {
        if(customRequest.getContent().contains("content")) {
            System.out.println("Authenticated with content");
        } else {
            System.out.println("Failed authentication with content");
        }
        super.authenticate(customRequest);
    }
}
