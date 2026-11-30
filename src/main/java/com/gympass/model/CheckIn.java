package com.gympass.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class CheckIn {
  private final String id;
  private final LocalDateTime criadoEm;
  private LocalDateTime validadoEm;
  private final String usuarioId;
  private final String academiaId;

  public CheckIn(String usuarioId, String academiaId) {
    this.id = UUID.randomUUID().toString();
    this.criadoEm = LocalDateTime.now();
    this.usuarioId = usuarioId;
    this.academiaId = academiaId;
  }

  public CheckIn(String usuarioId, String academiaId, LocalDateTime validadoEm) {
    this.id = UUID.randomUUID().toString();
    this.criadoEm = LocalDateTime.now();
    this.usuarioId = usuarioId;
    this.academiaId = academiaId;
    this.validadoEm = validadoEm;
  }

  public CheckIn(String usuarioId, LocalDateTime criadoEm, String academiaId) {
    this.id = UUID.randomUUID().toString();
    this.criadoEm = criadoEm;
    this.usuarioId = usuarioId;
    this.academiaId = academiaId;
  }

  public String getId() {
    return id;
  }

  public LocalDateTime getCriadoEm() {
    return criadoEm;
  }

  public void setValidadoEm(LocalDateTime validadoEm) {
    this.validadoEm = validadoEm;
  }

  public String getUsuarioId() {
    return usuarioId;
  }

  public String getAcademiaId() {
    return academiaId;
  }

  @Override
  public String toString() {
    return "CheckIn(id=" + id + ", criadoEm=" + criadoEm + ", validadoEm=" + validadoEm + ", usuarioId="
        + usuarioId + ", academiaId=" + academiaId + ")";
  }
}
