package com.tejas.design_patterns.chain_of_responsibility;

public class _100Notes extends ATMMachine {

    private Integer numberOfNotes;
    _100Notes(ATMMachine atmMachine) {
        super(atmMachine);
    }

    @Override
    void getNotes(Integer amount, String returnMessage) {

            numberOfNotes = (int) Math.floor(amount / 100);
            int remAmount = amount - (100 * numberOfNotes);
        returnMessage = returnMessage + " 100s : " + numberOfNotes;
        if (remAmount == 0) {
            System.out.println(returnMessage);
        } else {
            super.getNotes(remAmount, returnMessage);
        }
    }
}
