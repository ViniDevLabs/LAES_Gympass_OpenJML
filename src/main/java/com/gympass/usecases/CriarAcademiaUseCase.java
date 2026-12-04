package com.gympass.usecases;

import com.gympass.model.Academia;
import com.gympass.repositories.AcademiasRepository;

public class CriarAcademiaUseCase {

  private /*@ spec_public @*/ final AcademiasRepository academiasRepository;

  /*@ public normal_behavior
    @ requires academiasRepository != null;
    @ ensures this.academiasRepository == academiasRepository;
    @*/
  //@ pure
  public CriarAcademiaUseCase(AcademiasRepository academiasRepository) {
    this.academiasRepository = academiasRepository;
  }

  /*@ public normal_behavior
    @ requires nome != null;
    @ requires -90 <= academiaLatitude && academiaLatitude <= 90;
    @ requires -180 <= academiaLongitude && academiaLongitude <= 180;
    @ requires academiasRepository.quantidade < Integer.MAX_VALUE;
    @ assignable academiasRepository.quantidade, java.util.UUID.estadoAleatorio;
    @ ensures academiasRepository.quantidade == \old(academiasRepository.quantidade) + 1;
    @ ensures \result != null && \result.getId() != null;
    @ ensures \result.getNome() == nome;
    @ ensures \result.descricao == descricao && \result.telefone == telefone;
    @ ensures \result.getLatitude() == academiaLatitude;
    @ ensures \result.getLongitude() == academiaLongitude;
    @*/
  public Academia execute(String nome, /*@ nullable @*/ String descricao, /*@ nullable @*/ String telefone,
      double academiaLatitude, double academiaLongitude) {
    Academia academia = new Academia(nome, descricao, telefone, academiaLatitude, academiaLongitude);
    return academiasRepository.create(academia);
  }
}
