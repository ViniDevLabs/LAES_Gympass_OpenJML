package com.gympass.model;

import java.time.LocalDateTime;
import java.util.UUID;

import com.gympass.enums.FuncaoEnum;

public class Usuario {
  private String id;
  private String nome;
  private String email;
  private String senhaHash;
  private FuncaoEnum funcao;
  private LocalDateTime criadoEm;

  public Usuario() {
  }

  public Usuario(String nome, String email, String senhaHash) {
    this.id = UUID.randomUUID().toString();
    this.nome = nome;
    this.email = email;
    this.senhaHash = senhaHash;
    this.funcao = FuncaoEnum.MEMBRO;
    this.criadoEm = LocalDateTime.now();
  }

  public Usuario(String nome, String email, String senhaHash, FuncaoEnum funcao) {
    this.id = UUID.randomUUID().toString();
    this.nome = nome;
    this.email = email;
    this.senhaHash = senhaHash;
    this.funcao = funcao;
    this.criadoEm = LocalDateTime.now();
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public String getNome() {
    return nome;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getSenhaHash() {
    return senhaHash;
  }

  public void setSenhaHash(String senhaHash) {
    this.senhaHash = senhaHash;
  }

  @Override
  public String toString() {
    return "Usuario(id=" + id + ", nome=" + nome + ", email=" + email + ", senhaHash=" + senhaHash
        + ", funcao=" + funcao + ", criadoEm=" + criadoEm + ")";
  }
}
