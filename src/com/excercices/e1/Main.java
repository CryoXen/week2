package com.excercices.e1;

public class Main {
    public static void main(String[] args) {
        BankAccount alice = new BankAccount("Alice", 1000, false);
        BankAccount bob   = new BankAccount("Bob", 200, false);

        // Caso 1: transferencia exitosa
        System.out.println("--- Caso 1: Transferencia exitosa ---");
        try {
            alice.transfer(bob, 300);
        } catch (InsufficientBalanceException e) {
            System.out.println("Fallo: " + e.getMessage());
        }

        // Caso 2: saldo insuficiente
        System.out.println("\n--- Caso 2: Saldo insuficiente ---");
        try {
            bob.transfer(alice, 9999);
        } catch (InsufficientBalanceException e) {
            System.out.println("Fallo: " + e.getMessage() + " | Déficit: $" + e.getDeficit());
        }

        // Caso 3: monto inválido (unchecked, opcional capturar)
        System.out.println("\n--- Caso 3: Monto inválido ---");
        try {
            alice.transfer(bob, -50);
        } catch (InsufficientBalanceException e) {
            System.out.println("Fallo: " + e.getMessage());
        } catch (InvalidAmountException e) {
            System.out.println("Fallo: " + e.getMessage());
        }

        // Caso 4: cuenta bloqueada
        System.out.println("\n--- Caso 4: Cuenta bloqueada ---");
        alice.lock();
        try {
            alice.transfer(bob, 100);
        } catch (InsufficientBalanceException e) {
            System.out.println("Fallo: " + e.getMessage());
        } catch (AccountLockedException e) {
            System.out.println("Fallo: " + e.getMessage());
        }
    }
}