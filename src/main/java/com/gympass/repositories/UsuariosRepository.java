package com.gympass.repositories;

import java.util.Optional;

import com.gympass.model.Usuario;

public interface UsuariosRepository {
  //@ public model instance \datagroup conteudo;
  //@ public instance ghost int quantidade; in conteudo;

  //@ public invariant quantidade >= 0;

  /*@ public normal_behavior
    @ ensures \result.isPresent() ==>
    @     \result.get().id != null && \result.get().getId().equals(id);
    @ ensures \result.isPresent() ==>
    @     \result.get().email != null && \result.get().senhaHash != null;
    @*/
  //@ spec_pure
  Optional<Usuario> findById(String id);

  /*@ public normal_behavior
    @ ensures \result.isPresent() ==>
    @     \result.get().email != null && \result.get().getEmail().equals(email);
    @ ensures \result.isPresent() ==>
    @     \result.get().id != null && \result.get().senhaHash != null;
    @*/
  //@ spec_pure
  Optional<Usuario> findByEmail(String email);

  /*@ public normal_behavior
    @ requires quantidade < Integer.MAX_VALUE;
    @ requires usuario.id != null && usuario.email != null && usuario.senhaHash != null;
    @ assignable conteudo;
    @ ensures quantidade == \old(quantidade) + 1;
    @ ensures \result == usuario;
    @*/
  Usuario create(Usuario usuario);
}
