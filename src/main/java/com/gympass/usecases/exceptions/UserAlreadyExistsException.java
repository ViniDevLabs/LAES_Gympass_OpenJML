package com.gympass.usecases.exceptions;

public class UserAlreadyExistsException extends Exception {
  /*@ public normal_behavior
    @   ensures getMessage().equals("E-mail já cadastrado.");
    @*/
  //@ pure
  public UserAlreadyExistsException() {
    super("E-mail já cadastrado.");
  }

}
