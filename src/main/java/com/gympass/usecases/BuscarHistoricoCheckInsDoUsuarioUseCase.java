package com.gympass.usecases;

import java.util.List;

import com.gympass.model.CheckIn;
import com.gympass.repositories.CheckInsRepository;

public class BuscarHistoricoCheckInsDoUsuarioUseCase {

  private /*@ spec_public @*/ final CheckInsRepository checkInsRepository;

  /*@ public normal_behavior
    @ requires checkInsRepository != null;
    @ ensures this.checkInsRepository == checkInsRepository;
    @*/
  //@ pure
  public BuscarHistoricoCheckInsDoUsuarioUseCase(CheckInsRepository checkInsRepository) {
    this.checkInsRepository = checkInsRepository;
  }

  /*@ public normal_behavior
    @ requires usuarioId != null;
    @ ensures \result != null;
    @ ensures \result.size() <= checkInsRepository.quantidade;
    @*/
  //@ pure
  public List<CheckIn> execute(String usuarioId) {
    return checkInsRepository.findManyByUserId(usuarioId);
  }
}
