package com.gympass.usecases;

import java.util.List;

import com.gympass.model.Academia;
import com.gympass.repositories.AcademiasRepository;
import com.gympass.utils.Coordenada;

public class BuscarAcademiasProximasUseCase {

  private /*@ spec_public @*/ final AcademiasRepository academiasRepository;

  /*@ public normal_behavior
    @ requires academiasRepository != null;
    @ ensures this.academiasRepository == academiasRepository;
    @*/
  //@ pure
  public BuscarAcademiasProximasUseCase(AcademiasRepository academiasRepository) {
    this.academiasRepository = academiasRepository;
  }

  /*@ public normal_behavior
    @ requires -90 <= usuarioLatitude && usuarioLatitude <= 90;
    @ requires -180 <= usuarioLongitude && usuarioLongitude <= 180;
    @ ensures \result != null;
    @ ensures \result.size() <= academiasRepository.quantidade;
    @*/
  //@ pure
  public List<Academia> execute(double usuarioLatitude, double usuarioLongitude) {
    Coordenada coordenadaUsuario = new Coordenada(usuarioLatitude, usuarioLongitude);
    return academiasRepository.findManyNearby(coordenadaUsuario);
  }
}
