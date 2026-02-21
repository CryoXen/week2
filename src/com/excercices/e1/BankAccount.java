package com.excercices.e1;

public class BankAccount {
    private final String id;
    private double balance;
    private boolean locked;

    public BankAccount(String id, double balance, boolean locked) {
        this.id = id;
        this.balance = balance;
        this.locked = locked;
    }

    public void deposit(double amt){
        if(amt <= 0) throw new InvalidAmountException(amt);
        if(locked) throw new AccountLockedException(id);
        balance += amt;
    }

    public void withdraw(double amt) throws InsufficientBalanceException{
        if(amt <= 0) throw  new InvalidAmountException(amt);
        if(locked) throw new AccountLockedException(id);

        if(amt > balance){
            double deficit = amt - balance;
            throw  new InsufficientBalanceException(deficit);
        }
        balance -= amt;
    }

    public void transfer(BankAccount target, double amt) throws InsufficientBalanceException{
        // try-with-resources: el log se cierra solo al terminar
        try(TransactionLog log = new TransactionLog("TXN-" + id + "->" + target.id)){
            log.record("Intentando transferir $" + amt);
            this.withdraw(amt);     // puede lanzar checked o unchecked
            target.deposit(amt);
            log.record("Tranferencia exitosa");


        }
        // El TransactionLog.close() se ejecuta automáticamente aquí ↑
    }
    public double getBalance() { return balance; }
    public void lock() { this.locked = true; }
}

