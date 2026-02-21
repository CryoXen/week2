package com.excercices.e1;

public class TransactionLog implements AutoCloseable{
   private final String transactionId;

   public TransactionLog(String transactionId){
       this.transactionId = transactionId;
       System.out.println("[LOG] Iniciado transacción: " + transactionId);
   }

   public void record(String message){
       System.out.println("[LOG] " + transactionId + " -> " + message);
   }

   @Override
    public void close(){
       // Se llama automáticamente al salir del bloque try-with-resources
       System.out.println("[LOG] Cerrando transacción: " + transactionId);
   }
}
