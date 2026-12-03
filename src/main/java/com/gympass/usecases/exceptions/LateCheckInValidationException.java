package com.gympass.usecases.exceptions;

public class LateCheckInValidationException extends Exception {
  /*@ public normal_behavior
    @   ensures getMessage() != null;
    @   ensures getMessage().equals("O check-in apenas pode ser validado até 20 minutos depois de ser criado.");
    @*/
  //@ pure
  public LateCheckInValidationException() {
    super("O check-in apenas pode ser validado até 20 minutos depois de ser criado.");
  }
}
