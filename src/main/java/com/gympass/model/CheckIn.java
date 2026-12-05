package com.gympass.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class CheckIn {
  private /*@ spec_public @*/ final String id; //@ in modelString;
  private /*@ spec_public @*/ final LocalDateTime criadoEm; //@ in modelString;
  private /*@ spec_public nullable @*/ LocalDateTime validadoEm; //@ in modelString;
  private /*@ spec_public @*/ final String usuarioId; //@ in modelString;
  private /*@ spec_public @*/ final String academiaId; //@ in modelString;

  /*@ public represents modelString =
    @   "CheckIn(id=".chars + id.chars
    @   + ", criadoEm=".chars + criadoEm.modelString
    @   + ", validadoEm=".chars + (validadoEm == null ? "null".chars : validadoEm.modelString)
    @   + ", usuarioId=".chars + usuarioId.chars
    @   + ", academiaId=".chars + academiaId.chars
    @   + ")".chars;
    @*/

  //@ public constraint \old(validadoEm) != null ==> validadoEm != null;

  /*@ public normal_behavior
    @ requires usuarioId != null && academiaId != null;
    @ assignable UUID.estadoAleatorio, LocalDateTime.estadoRelogio;
    @ ensures id != null && criadoEm != null;
    @ ensures this.usuarioId == usuarioId && this.academiaId == academiaId;
    @ ensures validadoEm == null;
    @*/
  public CheckIn(String usuarioId, String academiaId) {
    String novoId = UUID.randomUUID().toString();
    LocalDateTime dataCriacao = LocalDateTime.now();
    this.id = novoId;
    this.criadoEm = dataCriacao;
    this.usuarioId = usuarioId;
    this.academiaId = academiaId;
    this.validadoEm = null;
  }

  /*@ public normal_behavior
    @ requires usuarioId != null && academiaId != null;
    @ assignable UUID.estadoAleatorio, LocalDateTime.estadoRelogio;
    @ ensures id != null && criadoEm != null;
    @ ensures this.usuarioId == usuarioId && this.academiaId == academiaId;
    @ ensures this.validadoEm == validadoEm;
    @*/
  public CheckIn(String usuarioId, String academiaId, /*@ nullable @*/ LocalDateTime validadoEm) {
    String novoId = UUID.randomUUID().toString();
    LocalDateTime dataCriacao = LocalDateTime.now();
    this.id = novoId;
    this.criadoEm = dataCriacao;
    this.usuarioId = usuarioId;
    this.academiaId = academiaId;
    this.validadoEm = validadoEm;
  }

  /*@ public normal_behavior
    @ requires usuarioId != null && academiaId != null && criadoEm != null;
    @ assignable UUID.estadoAleatorio;
    @ ensures id != null;
    @ ensures this.criadoEm == criadoEm;
    @ ensures this.usuarioId == usuarioId && this.academiaId == academiaId;
    @ ensures validadoEm == null;
    @*/
  public CheckIn(String usuarioId, LocalDateTime criadoEm, String academiaId) {
    this.id = UUID.randomUUID().toString();
    this.criadoEm = criadoEm;
    this.usuarioId = usuarioId;
    this.academiaId = academiaId;
    this.validadoEm = null;
  }

  /*@ public normal_behavior
    @ ensures \result == id;
    @*/
  //@ spec_pure
  public String getId() {
    return id;
  }

  /*@ public normal_behavior
    @ ensures \result == criadoEm;
    @*/
  //@ spec_pure
  public LocalDateTime getCriadoEm() {
    return criadoEm;
  }

  /*@ public normal_behavior
    @ requires this.validadoEm == null || validadoEm != null;
    @ assignable this.validadoEm;
    @ ensures this.validadoEm == validadoEm;
    @ ensures id == \old(id) && criadoEm == \old(criadoEm);
    @ ensures usuarioId == \old(usuarioId) && academiaId == \old(academiaId);
    @*/
  public void setValidadoEm(/*@ nullable @*/ LocalDateTime validadoEm) {
    this.validadoEm = validadoEm;
  }

  /*@ public normal_behavior
    @ ensures \result == usuarioId;
    @*/
  //@ spec_pure
  public String getUsuarioId() {
    return usuarioId;
  }

  /*@ public normal_behavior
    @ ensures \result == academiaId;
    @*/
  //@ spec_pure
  public String getAcademiaId() {
    return academiaId;
  }

  /*@ also public normal_behavior
    @ ensures \result != null;
    @*/
  //@ pure
  @Override
  public String toString() {
    String criadoEmTexto = criadoEm.toString();
    String validadoEmTexto = validadoEm == null ? "null" : validadoEm.toString();
    return "CheckIn(id=" + id + ", criadoEm=" + criadoEmTexto + ", validadoEm=" + validadoEmTexto + ", usuarioId="
        + usuarioId + ", academiaId=" + academiaId + ")";
  }
}
