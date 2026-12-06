package com.gympass.repositories.inmemory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.gympass.model.Academia;
import com.gympass.repositories.AcademiasRepository;
import com.gympass.utils.Coordenada;
import com.gympass.utils.CoordenadasUtil;

public class InMemoryAcademiasRepository implements AcademiasRepository {
  private /*@ spec_public @*/ final List<Academia> academias;
  //@ in conteudo;
  //@ maps academias.values \into conteudo;

  //@ public invariant quantidade == academias.size();

  //@ public invariant (\forall int k; 0 <= k < academias.size(); academias.get(k) != null);

  //@ public initially quantidade == 0;

  //@ public constraint \old(academias.size()) <= academias.size();

  /*@ public constraint
    @   (\forall int i; 0 <= i < \old(academias.size());
    @     academias.get(i) == \old(academias.get(i)));
    @*/

  /*@ public normal_behavior
    @*/
  //@ pure
  public InMemoryAcademiasRepository() {
    this.academias = new ArrayList<>();
    //@ set quantidade = 0;
  }

  /*@ also private normal_behavior
    @ ensures \result.isPresent() <==>
    @     (\exists int k; 0 <= k < academias.size(); academias.get(k).getId().equals(id));
    @ ensures \result.isPresent() ==>
    @     (\exists int k; 0 <= k < academias.size(); academias.get(k) == \result.get());
    @*/
  @Override
  public Optional<Academia> findById(String id) {
    //@ maintaining 0 <= i <= academias.size();
    //@ maintaining (\forall int k; 0 <= k < i; !academias.get(k).getId().equals(id));
    //@ decreases academias.size() - i;
    for (int i = 0; i < academias.size(); i++) {
      Academia academia = academias.get(i);
      if (academia.getId().equals(id)) {
        return Optional.of(academia);
      }
    }
    return Optional.empty();
  }

  /*@ also private normal_behavior
    @ ensures (\forall int j; 0 <= j < \result.size();
    @     (\exists int k; 0 <= k < academias.size(); \result.values[j] == academias.values[k]));
    @*/
  @Override
  public List<Academia> findManyNearby(Coordenada coordenada) {
    List<Academia> proximas = new ArrayList<>();
    //@ maintaining 0 <= i <= academias.size();
    //@ maintaining proximas.size() <= i;
    //@ maintaining (\forall int j; 0 <= j < proximas.size();
    //@     (\exists int k; 0 <= k < i; proximas.values[j] == academias.values[k]));
    //@ loop_writes i, proximas.values;
    //@ decreases academias.size() - i;
    for (int i = 0; i < academias.size(); i++) {
      Academia academia = academias.get(i);
      double distancia = CoordenadasUtil.getDistanciaEntreCoordenadas(coordenada,
          new Coordenada(academia.getLatitude(), academia.getLongitude()));
      if (distancia <= 10) {
        proximas.add(academia);
      }
    }
    return proximas;
  }

  /*@ also private normal_behavior
    @ ensures (\forall int j; 0 <= j < \result.size();
    @     (\exists int k; 0 <= k < academias.size(); \result.values[j] == academias.values[k]));
    @*/
  @Override
  public List<Academia> searchMany(String query) {
    List<Academia> encontradas = new ArrayList<>();
    //@ maintaining 0 <= i <= academias.size();
    //@ maintaining encontradas.size() <= i;
    //@ maintaining (\forall int j; 0 <= j < encontradas.size();
    //@     (\exists int k; 0 <= k < i; encontradas.values[j] == academias.values[k]));
    //@ loop_writes i, encontradas.values;
    //@ decreases academias.size() - i;
    for (int i = 0; i < academias.size(); i++) {
      Academia academia = academias.get(i);
      if (academia.getNome().contains(query)) {
        encontradas.add(academia);
      }
    }
    return encontradas;
  }

  /*@ also public normal_behavior
    @ requires quantidade < Integer.MAX_VALUE;
    @ ensures academias.size() == \old(academias.size()) + 1;
    @ ensures academias.get(academias.size() - 1) == academia;
    @ ensures (\forall int i; 0 <= i < \old(academias.size());
    @     academias.get(i) == \old(academias.get(i)));
    @*/
  @Override
  public Academia create(Academia academia) {
    academias.add(academia);
    //@ set quantidade = quantidade + 1;
    return academia;
  }
}
