package com.zeta;

public class CreditCardBase {
    private float dueAmount;
    private int number;
    protected String name;

    public void setName(String name) {
        this.name = name;
    }

    public void setDueAmount(float dueAmount) {
        this.dueAmount = dueAmount;
    }

    public String getName() {
        return name;
    }

    public float getDueAmount() {
        return dueAmount;
    }

    public CreditCardBase(String customerName){
        this.name=customerName;
    }
}
