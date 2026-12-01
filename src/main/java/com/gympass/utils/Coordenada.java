package com.gympass.utils;

public class Coordenada {
  //@ spec_public
  private final double latitude;
  //@ spec_public
  private final double longitude;

  //@ public invariant -90 <= latitude && latitude <= 90;
  //@ public invariant -180 <= longitude && longitude <= 180;

  /*@ public normal_behavior
    @ requires -90 <= latitude && latitude <= 90;
    @ requires -180 <= longitude && longitude <= 180;
    @ ensures this.latitude == latitude;
    @ ensures this.longitude == longitude;
    @*/
  //@ pure
  public Coordenada(double latitude, double longitude) {
    this.latitude = latitude;
    this.longitude = longitude;
  }

  /*@ public normal_behavior
    @ ensures \result == latitude;
    @*/
  //@ pure
  public double getLatitude() {
    return latitude;
  }

  /*@ public normal_behavior
    @ ensures \result == longitude;
    @*/
  //@ pure
  public double getLongitude() {
    return longitude;
  }
}
