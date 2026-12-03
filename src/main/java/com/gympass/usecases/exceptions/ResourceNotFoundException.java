package com.gympass.usecases.exceptions;

public class ResourceNotFoundException extends Exception {
  /*@ public normal_behavior
    @   ensures getMessage() != null;
    @   ensures getMessage().equals("Recurso não encontrado.");
    @*/
  //@ pure
  public ResourceNotFoundException() {
    super("Recurso não encontrado.");
  }

}
