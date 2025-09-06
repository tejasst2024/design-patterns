package com.tejas.design_patterns.decorator;


public class Customer extends CustomerDefaultToString {
    private final String cid;

    public Customer(String name, String cid) {
        super(name);
        this.cid = cid;
    }

    public String getCid() {
        return cid;
    }

    @Override
    public String toString() {
        return cid + " " + getName();
    }
}
