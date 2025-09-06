package com.tejas.design_patterns.chain_of_responsibility;

public abstract class ATMMachine {
    private static final Integer _2000 = 2000;
    private static final Integer _500 = 500;
    private static final Integer _100 = 100;

    ATMMachine nextAtmMachine;

    String returnMessage = "";

    Integer remainingAmount = 0;

    ATMMachine(ATMMachine atmMachine) {
        this.nextAtmMachine = atmMachine;
    }

    void getNotes(Integer amount, String returnMessage) {
        if (nextAtmMachine != null) {
            nextAtmMachine.getNotes(amount, returnMessage);
        } else {
            System.out.println("Invalid Amount");
        }
    }

}
