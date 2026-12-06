package com.gympass.usecases;

import java.util.Optional;

import com.gympass.model.Usuario;
import com.gympass.repositories.UsuariosRepository;
import com.gympass.usecases.exceptions.ResourceNotFoundException;

public class GetPerfilUsuarioUseCase {
  private /*@ spec_public @*/ UsuariosRepository usuariosRepository;

  /*@ public normal_behavior
    @ ensures this.usuariosRepository == usuariosRepository;
    @*/
  //@ pure
  public GetPerfilUsuarioUseCase(UsuariosRepository usuariosRepository) {
    this.usuariosRepository = usuariosRepository;
  }

  /*@ public normal_behavior
    @ requires usuarioId != null;
    @ requires usuariosRepository.findById(usuarioId).isPresent();
    @ assignable \nothing;
    @ ensures \result != null;
    @ ensures \result.id != null && \result.getId().equals(usuarioId);
    @ also
    @ public exceptional_behavior
    @ requires usuarioId != null;
    @ requires !usuariosRepository.findById(usuarioId).isPresent();
    @ assignable \nothing;
    @ signals_only ResourceNotFoundException;
    @ signals (ResourceNotFoundException e)
    @     e.getMessage() != null && e.getMessage().equals("Recurso não encontrado.");
    @*/
  public Usuario execute(String usuarioId) throws ResourceNotFoundException {
    Optional<Usuario> usuario = usuariosRepository.findById(usuarioId);

    if (usuario.isEmpty()) {
      throw new ResourceNotFoundException();
    }

    return usuario.get();
  }
}
