package com.gympass.model;

import java.util.UUID;

public class Academia {
  private /*@ spec_public @*/ String id; //@ in modelString;
  private /*@ spec_public @*/ String nome; //@ in modelString;
  private /*@ spec_public nullable @*/ String descricao; //@ in modelString;
  private /*@ spec_public nullable @*/ String telefone; //@ in modelString;
  private /*@ spec_public @*/ double latitude; //@ in modelString;
  private /*@ spec_public @*/ double longitude; //@ in modelString;

  /*@ public represents modelString =
    @   "Academia(id=".chars + id.chars
    @   + ", nome=".chars + nome.chars
    @   + ", descricao=".chars + (descricao == null ? "null".chars : descricao.chars)
    @   + ", telefone=".chars + (telefone == null ? "null".chars : telefone.chars)
    @   + ", latitude=".chars + Double.toString(latitude).chars
    @   + ", longitude=".chars + Double.toString(longitude).chars
    @   + ")".chars;
    @*/

  //@ public invariant -90 <= latitude && latitude <= 90;
  //@ public invariant -180 <= longitude && longitude <= 180;

  /*@ public normal_behavior
    @ assignable UUID.estadoAleatorio;
    @ ensures id != null && nome.equals("");
    @ ensures descricao == null && telefone == null;
    @ ensures latitude == 0.0 && longitude == 0.0;
    @*/
  public Academia() {
    this("", null, null, 0.0, 0.0);
  }

  /*@ public normal_behavior
    @ requires nome != null;
    @ requires -90 <= latitude && latitude <= 90;
    @ requires -180 <= longitude && longitude <= 180;
    @ assignable UUID.estadoAleatorio;
    @ ensures id != null;
    @ ensures this.nome == nome;
    @ ensures this.descricao == descricao && this.telefone == telefone;
    @ ensures this.latitude == latitude && this.longitude == longitude;
    @*/
  public Academia(String nome, /*@ nullable @*/ String descricao, /*@ nullable @*/ String telefone,
      double latitude, double longitude) {
    this.id = UUID.randomUUID().toString();
    this.nome = nome;
    this.descricao = descricao;
    this.telefone = telefone;
    this.latitude = latitude;
    this.longitude = longitude;
  }

  /*@ public normal_behavior
    @ ensures \result == id;
    @*/
  //@ spec_pure
  public String getId() {
    return id;
  }

  /*@ public normal_behavior
    @ requires id != null;
    @ assignable this.id;
    @ ensures this.id == id;
    @*/
  public void setId(String id) {
    this.id = id;
  }

  /*@ public normal_behavior
    @ ensures \result == nome;
    @*/
  //@ spec_pure
  public String getNome() {
    return nome;
  }

  /*@ public normal_behavior
    @ requires nome != null;
    @ assignable this.nome;
    @ ensures this.nome == nome;
    @*/
  public void setNome(String nome) {
    this.nome = nome;
  }

  /*@ public normal_behavior
    @ assignable this.descricao;
    @ ensures this.descricao == descricao;
    @*/
  public void setDescricao(/*@ nullable @*/ String descricao) {
    this.descricao = descricao;
  }

  /*@ public normal_behavior
    @ assignable this.telefone;
    @ ensures this.telefone == telefone;
    @*/
  public void setTelefone(/*@ nullable @*/ String telefone) {
    this.telefone = telefone;
  }

  /*@ public normal_behavior
    @ ensures \result == latitude;
    @ ensures -90 <= \result && \result <= 90;
    @*/
  //@ pure
  public double getLatitude() {
    return latitude;
  }

  /*@ public normal_behavior
    @ requires -90 <= latitude && latitude <= 90;
    @ assignable this.latitude;
    @ ensures this.latitude == latitude;
    @*/
  public void setLatitude(double latitude) {
    this.latitude = latitude;
  }

  /*@ public normal_behavior
    @ ensures \result == longitude;
    @ ensures -180 <= \result && \result <= 180;
    @*/
  //@ pure
  public double getLongitude() {
    return longitude;
  }

  /*@ public normal_behavior
    @ requires -180 <= longitude && longitude <= 180;
    @ assignable this.longitude;
    @ ensures this.longitude == longitude;
    @*/
  public void setLongitude(double longitude) {
    this.longitude = longitude;
  }

  /*@ also public normal_behavior
    @ ensures \result != null;
    @*/
  //@ pure
  @Override
  public String toString() {
    String latitudeTexto = Double.toString(latitude);
    String longitudeTexto = Double.toString(longitude);
    return "Academia(id=" + id + ", nome=" + nome + ", descricao=" + descricao + ", telefone=" + telefone
        + ", latitude=" + latitudeTexto + ", longitude=" + longitudeTexto + ")";
  }
}
