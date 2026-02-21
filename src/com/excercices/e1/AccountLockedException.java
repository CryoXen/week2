package com.excercices.e1;

public class AccountLockedException extends RuntimeException {
 public AccountLockedException(String accountId){
     super("La cuenta " + accountId + " está bloqueada.");
 }
}
