package com.tejas.design_patterns.chain_of_responsibility.authentication;

public class PayloadAuthentication extends Authentication {
    PayloadAuthentication(Authentication authentication) {
        super(authentication);
    }

    @Override
    public void authenticate(CustomRequest customRequest) {
        if(customRequest.getPayload().contains("payload")) {
            System.out.println("Authenticated with payload");
        } else {
            System.out.println("Failed authentication with payload");
        }
        super.authenticate(customRequest);
    }
}
