package com.gympass.model;

import java.time.LocalDateTime;
import java.util.UUID;

import com.gympass.enums.FuncaoEnum;

public class Usuario {
  private /*@ spec_public nullable @*/ String id; //@ in modelString;
  private /*@ spec_public nullable @*/ String nome; //@ in modelString;
  private /*@ spec_public nullable @*/ String email; //@ in modelString;
  private /*@ spec_public nullable @*/ String senhaHash; //@ in modelString;
  private /*@ spec_public nullable @*/ FuncaoEnum funcao; //@ in modelString;
  private /*@ spec_public nullable @*/ LocalDateTime criadoEm; //@ in modelString;

  /*@ public represents modelString =
    @   "Usuario(id=".chars + (id == null ? "null".chars : id.chars)
    @   + ", nome=".chars + (nome == null ? "null".chars : nome.chars)
    @   + ", email=".chars + (email == null ? "null".chars : email.chars)
    @   + ", senhaHash=".chars + (senhaHash == null ? "null".chars : senhaHash.chars)
    @   + ", funcao=".chars + (funcao == null ? "null".chars : funcao.name.chars)
    @   + ", criadoEm=".chars + (criadoEm == null ? "null".chars : criadoEm.modelString)
    @   + ")".chars;
    @*/

  /*@ public normal_behavior
    @ ensures id == null && nome == null && email == null;
    @ ensures senhaHash == null && funcao == null && criadoEm == null;
    @*/
  //@ pure
  public Usuario() {
  }

  /*@ public normal_behavior
    @ requires nome != null && email != null && senhaHash != null;
    @ assignable UUID.estadoAleatorio, LocalDateTime.estadoRelogio;
    @ ensures id != null && criadoEm != null;
    @ ensures this.nome == nome && this.email == email;
    @ ensures this.senhaHash == senhaHash;
    @ ensures funcao == FuncaoEnum.MEMBRO;
    @*/
  public Usuario(String nome, String email, String senhaHash) {
    String novoId = UUID.randomUUID().toString();
    LocalDateTime dataCriacao = LocalDateTime.now();
    this.id = novoId;
    this.nome = nome;
    this.email = email;
    this.senhaHash = senhaHash;
    this.funcao = FuncaoEnum.MEMBRO;
    this.criadoEm = dataCriacao;
  }

  /*@ public normal_behavior
    @ requires nome != null && email != null && senhaHash != null;
    @ requires funcao != null;
    @ assignable UUID.estadoAleatorio, LocalDateTime.estadoRelogio;
    @ ensures id != null && criadoEm != null;
    @ ensures this.nome == nome && this.email == email;
    @ ensures this.senhaHash == senhaHash && this.funcao == funcao;
    @*/
  public Usuario(String nome, String email, String senhaHash, FuncaoEnum funcao) {
    String novoId = UUID.randomUUID().toString();
    LocalDateTime dataCriacao = LocalDateTime.now();
    this.id = novoId;
    this.nome = nome;
    this.email = email;
    this.senhaHash = senhaHash;
    this.funcao = funcao;
    this.criadoEm = dataCriacao;
  }

  /*@ public normal_behavior
    @ ensures \result == id;
    @*/
  //@ spec_pure
  public /*@ nullable @*/ String getId() {
    return id;
  }

  /*@ public normal_behavior
    @ assignable this.id;
    @ ensures this.id == id;
    @*/
  public void setId(/*@ nullable @*/ String id) {
    this.id = id;
  }

  /*@ public normal_behavior
    @ ensures \result == nome;
    @*/
  //@ spec_pure
  public /*@ nullable @*/ String getNome() {
    return nome;
  }

  /*@ public normal_behavior
    @ ensures \result == email;
    @*/
  //@ spec_pure
  public /*@ nullable @*/ String getEmail() {
    return email;
  }

  /*@ public normal_behavior
    @ assignable this.email;
    @ ensures this.email == email;
    @ ensures id == \old(id);
    @*/
  public void setEmail(/*@ nullable @*/ String email) {
    this.email = email;
  }

  /*@ public normal_behavior
    @ ensures \result == senhaHash;
    @*/
  //@ spec_pure
  public /*@ nullable @*/ String getSenhaHash() {
    return senhaHash;
  }

  /*@ public normal_behavior
    @ assignable this.senhaHash;
    @ ensures this.senhaHash == senhaHash;
    @*/
  public void setSenhaHash(/*@ nullable @*/ String senhaHash) {
    this.senhaHash = senhaHash;
  }

  /*@ also public normal_behavior
    @ ensures \result != null;
    @*/
  //@ pure
  @Override
  public String toString() {
    String funcaoTexto = funcao == null ? "null" : funcao.name();
    String criadoEmTexto = criadoEm == null ? "null" : criadoEm.toString();
    return "Usuario(id=" + id + ", nome=" + nome + ", email=" + email + ", senhaHash=" + senhaHash
        + ", funcao=" + funcaoTexto + ", criadoEm=" + criadoEmTexto + ")";
  }
}
