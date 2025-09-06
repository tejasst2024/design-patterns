package com.tejas.design_patterns.decorator;

public class DecoratorMain {

    /***
     * When you wanted to change the default behavior of class.
     * The behavior which are allowed to over-ridden can be modified as required.
     * This is where exactly decorater pattern comes into picture.
     * You try to decorate the default behavior.
     * Here CustomerDefaultToString just has name,
     * Customer decorates it with cid and
     * OnlineCustomer decorate it with onlineCid
     */

    public static void main(String[] args) {
        OnlineCustomer onlineCustomer = new OnlineCustomer("Test1", "C1", "O1");
        System.out.println(onlineCustomer.toString());

        Customer customer = new Customer("Test", "C1");
        System.out.println(customer.toString());
        customer = onlineCustomer;
        System.out.println(customer.toString());

        CustomerDefaultToString defaultCustomer = new CustomerDefaultToString("Test1");
        System.out.println(defaultCustomer.toString());

        defaultCustomer = customer;
        System.out.println(defaultCustomer.toString());

    }
}
