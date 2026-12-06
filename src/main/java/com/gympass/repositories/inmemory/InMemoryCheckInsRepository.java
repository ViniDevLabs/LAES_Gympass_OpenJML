package com.gympass.repositories.inmemory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import com.gympass.model.CheckIn;
import com.gympass.repositories.CheckInsRepository;

public class InMemoryCheckInsRepository implements CheckInsRepository {
  private /*@ spec_public @*/ final ArrayList<CheckIn> checkIns;
  //@ in conteudo;
  //@ maps checkIns.objectState \into conteudo;

  //@ public invariant quantidade == checkIns.size();
  //@ public invariant (\forall int k; 0 <= k < checkIns.size(); checkIns.values[k] != null);
  //@ public initially quantidade == 0;
  //@ public constraint \old(checkIns.size()) <= checkIns.size();

  /*@ public normal_behavior
    @*/
  //@ pure
  public InMemoryCheckInsRepository() {
    this.checkIns = new ArrayList<>();
    //@ set quantidade = 0;
  }

  /*@ also private normal_behavior
    @ ensures \result.isPresent() <==>
    @     (\exists int k; 0 <= k < checkIns.size(); checkIns.get(k).getId().equals(id));
    @ ensures \result.isPresent() ==>
    @     (\exists int k; 0 <= k < checkIns.size(); checkIns.values[k] == \result.get());
    @*/
  @Override
  public Optional<CheckIn> findById(String id) {
    //@ maintaining 0 <= i <= checkIns.size();
    //@ maintaining (\forall int k; 0 <= k < i; !checkIns.get(k).getId().equals(id));
    //@ decreases checkIns.size() - i;
    for (int i = 0; i < checkIns.size(); i++) {
      CheckIn checkIn = checkIns.get(i);
      if (checkIn.getId().equals(id)) {
        return Optional.of(checkIn);
      }
    }
    return Optional.empty();
  }

  /*@ also private normal_behavior
    @ ensures \result.isPresent() <==>
    @     (\exists int k; 0 <= k < checkIns.size();
    @         checkIns.get(k).getUsuarioId().equals(userId)
    @         && checkIns.get(k).getCriadoEm().toLocalDate().equals(date));
    @ ensures \result.isPresent() ==>
    @     (\exists int k; 0 <= k < checkIns.size(); checkIns.values[k] == \result.get());
    @*/
  @Override
  public Optional<CheckIn> findByUserIdOnDate(String userId, LocalDate date) {
    //@ maintaining 0 <= i <= checkIns.size();
    //@ maintaining (\forall int k; 0 <= k < i;
    //@     !(checkIns.get(k).getUsuarioId().equals(userId)
    //@       && checkIns.get(k).getCriadoEm().toLocalDate().equals(date)));
    //@ decreases checkIns.size() - i;
    for (int i = 0; i < checkIns.size(); i++) {
      CheckIn checkIn = checkIns.get(i);
      if (checkIn.getUsuarioId().equals(userId) && checkIn.getCriadoEm().toLocalDate().equals(date)) {
        return Optional.of(checkIn);
      }
    }
    return Optional.empty();
  }

  /*@ also private normal_behavior
    @ ensures (\forall int j; 0 <= j < \result.size();
    @     (\exists int k; 0 <= k < checkIns.size(); \result.values[j] == checkIns.values[k]));
    @*/
  @Override
  public List<CheckIn> findManyByUserId(String userId) {
    List<CheckIn> encontrados = new ArrayList<>();
    //@ maintaining 0 <= i <= checkIns.size();
    //@ maintaining encontrados.size() <= i;
    //@ maintaining (\forall int j; 0 <= j < encontrados.size();
    //@     (\exists int k; 0 <= k < i; encontrados.values[j] == checkIns.values[k]));
    //@ loop_writes i, encontrados.values;
    //@ decreases checkIns.size() - i;
    for (int i = 0; i < checkIns.size(); i++) {
      CheckIn checkIn = checkIns.get(i);
      if (checkIn.getUsuarioId().equals(userId)) {
        encontrados.add(checkIn);
      }
    }
    return Collections.unmodifiableList(encontrados);
  }

  @Override
  public int countByUserId(String userId) {
    int total = 0;
    //@ maintaining 0 <= i <= checkIns.size();
    //@ maintaining 0 <= total <= i;
    //@ loop_writes i, total;
    //@ decreases checkIns.size() - i;
    for (int i = 0; i < checkIns.size(); i++) {
      if (checkIns.get(i).getUsuarioId().equals(userId)) {
        total++;
      }
    }
    return total;
  }

  /*@ also public normal_behavior
    @ requires quantidade < Integer.MAX_VALUE;
    @ ensures checkIns.get(checkIns.size() - 1) == checkIn;
    @ ensures (\forall int i; 0 <= i < \old(checkIns.size());
    @     checkIns.values[i] == \old(checkIns.values[i]));
    @*/
  @Override
  public CheckIn create(CheckIn checkIn) {
    this.checkIns.add(checkIn);
    //@ set quantidade = quantidade + 1;
    return checkIn;
  }

  /*@ also private normal_behavior
    @ ensures !(\exists int k; 0 <= k < \old(checkIns.size());
    @     \old(checkIns.get(k).getId().equals(checkIn.getId())))
    @     ==> checkIns.values == \old(checkIns.values);
    @*/
  @Override
  public CheckIn save(CheckIn checkIn) {
    int index = indiceDe(checkIn.getId());
    if (index >= 0) {
      checkIns.set(index, checkIn);
    }
    return checkIn;
  }

  /*@ private normal_behavior
    @ requires checkIns != null;
    @ requires checkIns.size() >= 0;
    @ requires (\forall int k; 0 <= k < checkIns.size(); checkIns.values[k] != null);
    @ ensures -1 <= \result && \result < checkIns.size();
    @ ensures \result >= 0 ==> checkIns.get(\result).getId().equals(id);
    @ ensures \result == -1 <==>
    @     (\forall int k; 0 <= k < checkIns.size(); !checkIns.get(k).getId().equals(id));
    @ ensures (\forall int k; 0 <= k < \result; !checkIns.get(k).getId().equals(id));
    @*/
  //@ pure helper
  private int indiceDe(String id) {
    //@ maintaining 0 <= i <= checkIns.size();
    //@ maintaining (\forall int k; 0 <= k < i; !checkIns.get(k).getId().equals(id));
    //@ loop_writes i;
    //@ decreases checkIns.size() - i;
    for (int i = 0; i < checkIns.size(); i++) {
      if (checkIns.get(i).getId().equals(id)) {
        return i;
      }
    }
    return -1;
  }

}
