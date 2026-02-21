package com.excercices.e1;

public class InvalidAmountException extends RuntimeException {
    public InvalidAmountException(double amount) {
        super("Monto inválido: " + amount + ". Debe ser mayor a 0.");
    }
}