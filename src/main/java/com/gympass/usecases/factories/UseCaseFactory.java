package com.gympass.usecases.factories;

import com.gympass.repositories.inmemory.*;
import com.gympass.usecases.*;

public final class UseCaseFactory {
  private /*@ spec_public @*/ static final InMemoryAcademiasRepository inMemoryAcademiasRepository = new InMemoryAcademiasRepository();
  private /*@ spec_public @*/ static final InMemoryCheckInsRepository inMemoryCheckInsRepository = new InMemoryCheckInsRepository();
  private /*@ spec_public @*/ static final InMemoryUsuariosRepository inMemoryUsuariosRepository = new InMemoryUsuariosRepository();

  /*@ private normal_behavior
    @*/
  //@ pure
  private UseCaseFactory() {
  }

  /*@ public normal_behavior
    @ ensures \result != null && \fresh(\result);
    @ ensures \result.usuariosRepository == inMemoryUsuariosRepository;
    @*/
  //@ pure
  public static AutenticarUseCase makeAutenticarUseCase() {
    return new AutenticarUseCase(inMemoryUsuariosRepository);
  }

  /*@ public normal_behavior
    @ ensures \result != null && \fresh(\result);
    @ ensures \result.academiasRepository == inMemoryAcademiasRepository;
    @*/
  //@ pure
  public static BuscarAcademiasProximasUseCase makeBuscarAcademiasProximasUseCase() {
    return new BuscarAcademiasProximasUseCase(inMemoryAcademiasRepository);
  }

  /*@ public normal_behavior
    @ ensures \result != null && \fresh(\result);
    @ ensures \result.checkInsRepository == inMemoryCheckInsRepository;
    @*/
  //@ pure
  public static BuscarHistoricoCheckInsDoUsuarioUseCase makeBuscarHistoricoCheckInsDoUsuarioUseCase() {
    return new BuscarHistoricoCheckInsDoUsuarioUseCase(inMemoryCheckInsRepository);
  }

  /*@ public normal_behavior
    @ ensures \result != null && \fresh(\result);
    @ ensures \result.usuariosRepository == inMemoryUsuariosRepository;
    @*/
  //@ pure
  public static CadastrarUseCase makeCadastrarUseCase() {
    return new CadastrarUseCase(inMemoryUsuariosRepository);
  }

  /*@ public normal_behavior
    @ ensures \result != null && \fresh(\result);
    @ ensures \result.checkInsRepository == inMemoryCheckInsRepository;
    @ ensures \result.academiasRepository == inMemoryAcademiasRepository;
    @*/
  //@ pure
  public static CheckInUseCase makeCheckInUseCase() {
    return new CheckInUseCase(inMemoryCheckInsRepository, inMemoryAcademiasRepository);
  }

  /*@ public normal_behavior
    @ ensures \result != null && \fresh(\result);
    @ ensures \result.academiasRepository == inMemoryAcademiasRepository;
    @*/
  //@ pure
  public static CriarAcademiaUseCase makeCriarAcademiaUseCase() {
    return new CriarAcademiaUseCase(inMemoryAcademiasRepository);
  }

  /*@ public normal_behavior
    @ ensures \result != null && \fresh(\result);
    @ ensures \result.checkInsRepository == inMemoryCheckInsRepository;
    @*/
  //@ pure
  public static GetMetricasUsuarioUseCase makeGetMetricasUsuarioUseCase() {
    return new GetMetricasUsuarioUseCase(inMemoryCheckInsRepository);
  }

  /*@ public normal_behavior
    @ ensures \result != null && \fresh(\result);
    @ ensures \result.usuariosRepository == inMemoryUsuariosRepository;
    @*/
  //@ pure
  public static GetPerfilUsuarioUseCase makeGetPerfilUsuarioUseCase() {
    return new GetPerfilUsuarioUseCase(inMemoryUsuariosRepository);
  }

  /*@ public normal_behavior
    @ ensures \result != null && \fresh(\result);
    @ ensures \result.academiasRepository == inMemoryAcademiasRepository;
    @*/
  //@ pure
  public static PesquisarAcademiasUseCase makePesquisarAcademiasUseCase() {
    return new PesquisarAcademiasUseCase(inMemoryAcademiasRepository);
  }

  /*@ public normal_behavior
    @ ensures \result != null && \fresh(\result);
    @ ensures \result.checkInsRepository == inMemoryCheckInsRepository;
    @*/
  //@ pure
  public static ValidarCheckInUseCase makeValidarCheckInUseCase() {
    return new ValidarCheckInUseCase(inMemoryCheckInsRepository);
  }

}
