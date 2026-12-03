package com.gympass.usecases.exceptions;

public class MaxDistanceException extends Exception {
  /*@ public normal_behavior
    @   ensures getMessage() != null;
    @   ensures getMessage().equals("Distância máxima atingida.");
    @*/
  //@ pure
  public MaxDistanceException() {
    super("Distância máxima atingida.");
  }
}
