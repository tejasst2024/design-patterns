package com.tejas.design_patterns.chain_of_responsibility;

public class ChainOfResponsibilityMain {

    /**
     *  Usage :
     *  1. ATM/Vending Machine
     *  2. Logger
     */
    public static void main(String[] args) {
        ATMMachine atmMachine = new _2000Notes(new _500Notes(new _100Notes(null)));
        atmMachine.getNotes(2700, "");
    }
}
