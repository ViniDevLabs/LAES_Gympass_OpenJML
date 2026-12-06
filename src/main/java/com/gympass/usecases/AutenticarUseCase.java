package com.gympass.usecases;

import java.util.Optional;

import org.mindrot.jbcrypt.BCrypt;

import com.gympass.model.Usuario;
import com.gympass.repositories.UsuariosRepository;
import com.gympass.usecases.exceptions.InvalidCredentialsException;

public class AutenticarUseCase {
  private /*@ spec_public @*/ UsuariosRepository usuariosRepository;

  /*@ public normal_behavior
    @ ensures this.usuariosRepository == usuariosRepository;
    @*/
  //@ pure
  public AutenticarUseCase(UsuariosRepository usuariosRepository) {
    this.usuariosRepository = usuariosRepository;
  }

  /*@ public normal_behavior
    @ requires email != null && senha != null;
    @ requires usuariosRepository.findByEmail(email).isPresent();
    @ requires BCrypt.checkpw(senha, usuariosRepository.findByEmail(email).get().senhaHash);
    @ assignable \nothing;
    @ ensures \result != null;
    @ ensures \result.email != null && \result.getEmail().equals(email);
    @ ensures \result.senhaHash != null && BCrypt.checkpw(senha, \result.senhaHash);
    @ also
    @ public exceptional_behavior
    @ requires email != null && senha != null;
    @ requires !usuariosRepository.findByEmail(email).isPresent()
    @     || !BCrypt.checkpw(senha, usuariosRepository.findByEmail(email).get().senhaHash);
    @ assignable \nothing;
    @ signals_only InvalidCredentialsException;
    @ signals (InvalidCredentialsException e)
    @     e.getMessage() != null && e.getMessage().equals("Credenciais inválidas.");
    @*/
  public Usuario execute(String email, String senha) throws InvalidCredentialsException {
    Optional<Usuario> usuario = usuariosRepository.findByEmail(email);

    if (usuario.isEmpty()) {
      throw new InvalidCredentialsException();
    }

    boolean senhaCorreta = BCrypt.checkpw(senha, usuario.get().getSenhaHash());

    if (!senhaCorreta) {
      throw new InvalidCredentialsException();
    }

    return usuario.get();
  }
}
