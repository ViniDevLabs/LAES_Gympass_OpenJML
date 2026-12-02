package com.gympass.enums;

public enum FuncaoEnum {
  ADMIN("Administrador"),
  MEMBRO("Membro");

  private /*@ spec_public @*/ String descricao;

  /*@ normal_behavior
    @ requires descricao != null;
    @ ensures this.descricao == descricao;
    @*/
  //@ pure
  FuncaoEnum(String descricao) {
    this.descricao = descricao;
  }

  /*@ public normal_behavior
    @ ensures \result == descricao;
    @*/
  //@ pure
  public String getDescricao() {
    return descricao;
  }

}
