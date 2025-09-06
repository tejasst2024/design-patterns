package com.tejas.design_patterns.chain_of_responsibility;

public class _500Notes extends ATMMachine {


    private Integer numberOfNotes;

    _500Notes(ATMMachine atmMachine) {
        super(atmMachine);
    }

    @Override
    void getNotes(Integer amount, String returnMessage) {

            numberOfNotes = (int) Math.floor(amount / 500);
        int remAmount = amount - (500 * numberOfNotes);
        returnMessage = returnMessage + " 500s : " + numberOfNotes;

        if (remAmount == 0) {
                System.out.println(returnMessage);
            } else {
                super.getNotes(remAmount, returnMessage);
        }
    }
}
