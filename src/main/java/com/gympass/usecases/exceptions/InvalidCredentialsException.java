package com.gympass.usecases.exceptions;

public class InvalidCredentialsException extends Exception {
  /*@ public normal_behavior
    @   ensures getMessage() != null;
    @   ensures getMessage().equals("Credenciais inválidas.");
    @*/
  //@ pure
  public InvalidCredentialsException() {
    super("Credenciais inválidas.");
  }
}
