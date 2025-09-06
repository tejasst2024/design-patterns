package com.tejas.design_patterns.chain_of_responsibility;

public class _2000Notes extends ATMMachine {

    private Integer numberOfNotes = 0;

    _2000Notes(ATMMachine atmMachine) {
        super(atmMachine);
    }

    @Override
    void getNotes(Integer amount, String returnMessage) {

            numberOfNotes = (int) Math.floor(amount / 2000);
            int remAmount = amount - (2000 * numberOfNotes);
        returnMessage = returnMessage + " 2000s : " + numberOfNotes;
        if (remAmount == 0) {
            System.out.println(returnMessage);
        } else {
            super.getNotes(remAmount, returnMessage);
        }
    }
}
