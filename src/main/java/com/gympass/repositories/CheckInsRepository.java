package com.gympass.repositories;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.gympass.model.CheckIn;

public interface CheckInsRepository {
  //@ public model instance \datagroup conteudo;
  //@ public instance ghost int quantidade; in conteudo;
  //@ public invariant quantidade >= 0;

  /*@ public normal_behavior
    @ ensures \result.isPresent() ==> \result.get().getId().equals(id);
    @*/
  //@ spec_pure
  Optional<CheckIn> findById(String id);

  /*@ public normal_behavior
    @ ensures \result.isPresent() ==> \result.get().getUsuarioId().equals(userId)
    @     && \result.get().getCriadoEm().toLocalDate().equals(date);
    @*/
  //@ pure
  Optional<CheckIn> findByUserIdOnDate(String userId, LocalDate date);

  /*@ public normal_behavior
    @ ensures \result.size() <= quantidade;
    @*/
  //@ pure
  List<CheckIn> findManyByUserId(String userId);

  /*@ public normal_behavior
    @ ensures 0 <= \result && \result <= quantidade;
    @*/
  //@ pure
  int countByUserId(String userId);

  /*@ public normal_behavior
    @ requires quantidade < Integer.MAX_VALUE;
    @ assignable conteudo;
    @ ensures quantidade == \old(quantidade) + 1;
    @ ensures \result == checkIn;
    @*/
  CheckIn create(CheckIn checkIn);

  /*@ public normal_behavior
    @ assignable conteudo;
    @ ensures quantidade == \old(quantidade);
    @ ensures \result == checkIn;
    @*/
  CheckIn save(CheckIn checkIn);
}
