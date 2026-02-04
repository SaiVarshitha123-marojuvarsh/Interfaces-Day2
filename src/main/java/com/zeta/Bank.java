package com.zeta;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    List<CreditCardBase> cards = new ArrayList<>();
    CreditCardBase issueCard(String customerName){
        if(customerName==null){
            //
        }
        CreditCardBase card = new EmeraldCreditCard(customerName);
        cards.add(card);
        return card;
    }

}
