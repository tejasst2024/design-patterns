package com.tejas.design_patterns.chain_of_responsibility.authentication;

public abstract class Authentication {

    private Authentication nextAuthentication;

    Authentication(Authentication authentication) {
        this.nextAuthentication = authentication;
    }

    void authenticate(CustomRequest customRequest) {
        if (nextAuthentication != null) {
            nextAuthentication.authenticate(customRequest);
        }
    }
}
