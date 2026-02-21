package com.excercices.e1;

public class InsufficientBalanceException extends Exception{
    private final double deficit;

    public InsufficientBalanceException(double deficit){
        super("Saldo insuficente. Falta: $" + deficit);
        this.deficit = deficit;
    }

    public double getDeficit(){
        return deficit;
    }


}
