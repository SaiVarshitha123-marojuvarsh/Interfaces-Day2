package com.zeta;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Bank bank=new Bank();
        bank.issueCard("Varshitha");
        bank.issueCard("Likitha");
        System.out.println(bank.cards);
        for(int i = 0; i < bank.cards.size(); i++){
            CreditCardBase c = bank.cards.get(i);
            System.out.println(c.name);
        }
    }
}