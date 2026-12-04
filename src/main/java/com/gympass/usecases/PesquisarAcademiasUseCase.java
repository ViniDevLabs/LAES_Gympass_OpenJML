package com.gympass.usecases;

import java.util.List;

import com.gympass.model.Academia;
import com.gympass.repositories.AcademiasRepository;

public class PesquisarAcademiasUseCase {

  private /*@ spec_public @*/ final AcademiasRepository academiasRepository;

  /*@ public normal_behavior
    @ requires academiasRepository != null;
    @ ensures this.academiasRepository == academiasRepository;
    @*/
  //@ pure
  public PesquisarAcademiasUseCase(AcademiasRepository academiasRepository) {
    this.academiasRepository = academiasRepository;
  }

  /*@ public normal_behavior
    @ requires query != null;
    @ ensures \result != null;
    @ ensures \result.size() <= academiasRepository.quantidade;
    @*/
  //@ pure
  public List<Academia> execute(String query) {
    return academiasRepository.searchMany(query);
  }
}
