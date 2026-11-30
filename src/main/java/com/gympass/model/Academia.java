package com.gympass.model;

import java.util.UUID;

public class Academia {
  private String id;
  private String nome;
  private String descricao;
  private String telefone;
  private double latitude;
  private double longitude;

  public Academia() {
  }

  public Academia(String nome, String descricao, String telefone, double latitude, double longitude) {
    this.id = UUID.randomUUID().toString();
    this.nome = nome;
    this.descricao = descricao;
    this.telefone = telefone;
    this.latitude = latitude;
    this.longitude = longitude;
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

  public void setNome(String nome) {
    this.nome = nome;
  }

  public void setDescricao(String descricao) {
    this.descricao = descricao;
  }

  public void setTelefone(String telefone) {
    this.telefone = telefone;
  }

  public double getLatitude() {
    return latitude;
  }

  public void setLatitude(double latitude) {
    this.latitude = latitude;
  }

  public double getLongitude() {
    return longitude;
  }

  public void setLongitude(double longitude) {
    this.longitude = longitude;
  }

  @Override
  public String toString() {
    return "Academia(id=" + id + ", nome=" + nome + ", descricao=" + descricao + ", telefone=" + telefone
        + ", latitude=" + latitude + ", longitude=" + longitude + ")";
  }
}
