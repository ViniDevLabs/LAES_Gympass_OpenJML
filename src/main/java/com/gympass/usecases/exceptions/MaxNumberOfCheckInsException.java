package com.gympass.usecases.exceptions;

public class MaxNumberOfCheckInsException extends Exception {
  /*@ public normal_behavior
    @   ensures getMessage() != null;
    @   ensures getMessage().equals("Número máximo de check-ins atingido.");
    @*/
  //@ pure
  public MaxNumberOfCheckInsException() {
    super("Número máximo de check-ins atingido.");
  }

}
