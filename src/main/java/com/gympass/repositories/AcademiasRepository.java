package com.gympass.repositories;

import java.util.List;
import java.util.Optional;

import com.gympass.model.Academia;
import com.gympass.utils.Coordenada;

public interface AcademiasRepository {
  //@ public model instance \datagroup conteudo;
  //@ public instance ghost int quantidade; in conteudo;

  //@ public invariant quantidade >= 0;

  /*@ public normal_behavior
    @ ensures \result.isPresent() ==> \result.get().getId().equals(id);
    @*/
  //@ pure
  Optional<Academia> findById(String id);

  /*@ public normal_behavior
    @ ensures \result.size() <= quantidade;
    @*/
  //@ pure
  List<Academia> findManyNearby(Coordenada coordenada);

  /*@ public normal_behavior
    @ ensures \result.size() <= quantidade;
    @*/
  //@ pure
  List<Academia> searchMany(String query);

  /*@ public normal_behavior
    @ requires quantidade < Integer.MAX_VALUE;
    @ assignable conteudo;
    @ ensures quantidade == \old(quantidade) + 1;
    @ ensures \result == academia;
    @*/
  Academia create(Academia academia);
}
