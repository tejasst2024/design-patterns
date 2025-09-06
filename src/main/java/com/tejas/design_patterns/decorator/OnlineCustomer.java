package com.tejas.design_patterns.decorator;

public class OnlineCustomer extends Customer {
    private String onlineCustomerId;

    public OnlineCustomer(String name, String cid, String onlineCustomerId) {
        super(name, cid);
        this.onlineCustomerId = onlineCustomerId;
    }

    public String getOnlineCustomerId() {
        return onlineCustomerId;
    }

    @Override
    public String toString() {
        return "This is an Online Customer with onlineCustomerId: " + onlineCustomerId + ", cid: " +  getCid() + ", name: " + getName();
    }
}
