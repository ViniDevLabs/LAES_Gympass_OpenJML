package com.gympass.utils;

public final class CoordenadasUtil {

  /*@ private normal_behavior
    @*/
  //@ pure
  private CoordenadasUtil() {
  }

  /*@ public normal_behavior
    @ requires de != null && para != null;
    @ ensures (de.getLatitude() == para.getLatitude()
    @     && de.getLongitude() == para.getLongitude()) ==> \result == 0;
    @ ensures \result >= 0;
    @*/
  //@ pure
  //@ @org.jmlspecs.annotation.Options({"--prover=cvc5", "--timeout=60"})
  public static double getDistanciaEntreCoordenadas(Coordenada de, Coordenada para) {
    if (de.getLatitude() == para.getLatitude() && de.getLongitude() == para.getLongitude()) {
      return 0;
    }

    double deRadiano = (Math.PI * de.getLatitude()) / 180;
    double paraRadiano = (Math.PI * para.getLatitude()) / 180;

    double theta = de.getLongitude() - para.getLongitude();
    double thetaRadiano = (Math.PI * theta) / 180;

    double distancia = Math.sin(deRadiano) * Math.sin(paraRadiano)
        + Math.cos(deRadiano) * Math.cos(paraRadiano) * Math.cos(thetaRadiano);

    if (distancia > 1) {
      distancia = 1;
    }
    if (distancia < -1) {
      distancia = -1;
    }

    //@ assert -1 <= distancia && distancia <= 1;
    distancia = Math.acos(distancia);
    //@ assert 0 <= distancia && distancia <= Math.PI;
    distancia = (distancia * 180) / Math.PI;
    distancia = distancia * 60 * 1.1515;
    distancia = distancia * 1.609344;

    return distancia; // em quilômetros
  }
}
