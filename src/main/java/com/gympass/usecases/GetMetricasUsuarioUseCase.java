package com.gympass.usecases;

import com.gympass.repositories.CheckInsRepository;

public class GetMetricasUsuarioUseCase {

  private /*@ spec_public @*/ final CheckInsRepository checkInsRepository;

  /*@ public normal_behavior
    @ requires checkInsRepository != null;
    @ ensures this.checkInsRepository == checkInsRepository;
    @*/
  //@ pure
  public GetMetricasUsuarioUseCase(CheckInsRepository checkInsRepository) {
    this.checkInsRepository = checkInsRepository;
  }

  /*@ public normal_behavior
    @ requires usuarioId != null;
    @ ensures 0 <= \result && \result <= checkInsRepository.quantidade;
    @*/
  //@ pure
  public int execute(String usuarioId) {
    return checkInsRepository.countByUserId(usuarioId);
  }
}
