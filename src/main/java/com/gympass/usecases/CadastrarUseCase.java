package com.gympass.usecases;

import org.mindrot.jbcrypt.BCrypt;

import com.gympass.model.Usuario;
import com.gympass.repositories.UsuariosRepository;
import com.gympass.usecases.exceptions.UserAlreadyExistsException;

public class CadastrarUseCase {
  private /*@ spec_public @*/ UsuariosRepository usuariosRepository;

  /*@ public normal_behavior
    @ ensures this.usuariosRepository == usuariosRepository;
    @*/
  //@ pure
  public CadastrarUseCase(UsuariosRepository usuariosRepository) {
    this.usuariosRepository = usuariosRepository;
  }

  /*@ public behavior
    @ requires nome != null && email != null && senha != null;
    @ requires usuariosRepository.quantidade < Integer.MAX_VALUE;
    @ assignable usuariosRepository.conteudo, BCrypt.estadoAleatorio,
    @     java.util.UUID.estadoAleatorio, java.time.LocalDateTime.estadoRelogio;
    @ ensures \result != null && \fresh(\result);
    @ ensures \result.nome == nome && \result.email == email;
    @ ensures \result.id != null && \result.senhaHash != null;
    @ ensures BCrypt.checkpw(senha, \result.senhaHash);
    @ ensures usuariosRepository.quantidade == \old(usuariosRepository.quantidade) + 1;
    @ signals_only UserAlreadyExistsException;
    @ signals (UserAlreadyExistsException e)
    @     usuariosRepository.quantidade == \old(usuariosRepository.quantidade);
    @ signals (UserAlreadyExistsException e)
    @     e.getMessage() != null && e.getMessage().equals("E-mail já cadastrado.");
    @*/
  public Usuario execute(String nome, String email, String senha) throws UserAlreadyExistsException {
    String senhaHash = BCrypt.hashpw(senha, BCrypt.gensalt(6));

    boolean usuarioComMesmoEmail = usuariosRepository.findByEmail(email).isPresent();

    if (usuarioComMesmoEmail) {
      throw new UserAlreadyExistsException();
    }

    Usuario usuario = new Usuario(nome, email, senhaHash);
    return usuariosRepository.create(usuario);
  }
}
