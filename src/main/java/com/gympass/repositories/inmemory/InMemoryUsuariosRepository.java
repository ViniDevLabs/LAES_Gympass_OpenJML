package com.gympass.repositories.inmemory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.gympass.model.Usuario;
import com.gympass.repositories.UsuariosRepository;

public class InMemoryUsuariosRepository implements UsuariosRepository {
  private /*@ spec_public @*/ final List<Usuario> usuarios;
  //@ in conteudo;
  //@ maps usuarios.values \into conteudo;

  //@ public invariant quantidade == usuarios.size();

  /*@ public invariant (\forall int k; 0 <= k < usuarios.size();
    @     usuarios.get(k) != null && usuarios.get(k).id != null
    @     && usuarios.get(k).email != null && usuarios.get(k).senhaHash != null);
    @*/

  //@ public initially quantidade == 0;

  //@ public constraint \old(usuarios.size()) <= usuarios.size();

  /*@ public constraint
    @   (\forall int i; 0 <= i < \old(usuarios.size());
    @     usuarios.get(i) == \old(usuarios.get(i)));
    @*/

  /*@ public normal_behavior
    @*/
  //@ pure
  public InMemoryUsuariosRepository() {
    this.usuarios = new ArrayList<>();
    //@ set quantidade = 0;
  }

  /*@ also private normal_behavior
    @ ensures \result.isPresent() <==>
    @     (\exists int k; 0 <= k < usuarios.size(); usuarios.get(k).getId().equals(id));
    @ ensures \result.isPresent() ==>
    @     (\exists int k; 0 <= k < usuarios.size(); usuarios.get(k) == \result.get());
    @*/
  @Override
  public Optional<Usuario> findById(String id) {
    //@ maintaining 0 <= i <= usuarios.size();
    //@ maintaining (\forall int k; 0 <= k < i; !usuarios.get(k).getId().equals(id));
    //@ decreases usuarios.size() - i;
    for (int i = 0; i < usuarios.size(); i++) {
      Usuario usuario = usuarios.get(i);
      if (usuario.getId().equals(id)) {
        return Optional.of(usuario);
      }
    }
    return Optional.empty();
  }

  /*@ also private normal_behavior
    @ ensures \result.isPresent() <==>
    @     (\exists int k; 0 <= k < usuarios.size(); usuarios.get(k).getEmail().equals(email));
    @ ensures \result.isPresent() ==>
    @     (\exists int k; 0 <= k < usuarios.size(); usuarios.get(k) == \result.get());
    @*/
  @Override
  public Optional<Usuario> findByEmail(String email) {
    //@ maintaining 0 <= i <= usuarios.size();
    //@ maintaining (\forall int k; 0 <= k < i; !usuarios.get(k).getEmail().equals(email));
    //@ decreases usuarios.size() - i;
    for (int i = 0; i < usuarios.size(); i++) {
      Usuario usuario = usuarios.get(i);
      if (usuario.getEmail().equals(email)) {
        return Optional.of(usuario);
      }
    }
    return Optional.empty();
  }

  /*@ also public normal_behavior
    @ requires quantidade < Integer.MAX_VALUE;
    @ requires usuario.id != null && usuario.email != null && usuario.senhaHash != null;
    @ ensures usuarios.size() == \old(usuarios.size()) + 1;
    @ ensures usuarios.get(usuarios.size() - 1) == usuario;
    @ ensures (\forall int i; 0 <= i < \old(usuarios.size());
    @     usuarios.get(i) == \old(usuarios.get(i)));
    @*/
  @Override
  public Usuario create(Usuario usuario) {
    this.usuarios.add(usuario);
    //@ set quantidade = quantidade + 1;
    return usuario;
  }

}
