package com.tejas.design_patterns.chain_of_responsibility.authentication;

public class TokenAuthentication extends Authentication {

    TokenAuthentication(Authentication authentication) {
        super(authentication);
    }

    @Override
    public void authenticate(CustomRequest customRequest) {
        if(customRequest.getToken().contains("token")) {
            System.out.println("Authenticated with token");
        } else {
            System.out.println("Failed authentication with token");
        }
        super.authenticate(customRequest);
    }
}
