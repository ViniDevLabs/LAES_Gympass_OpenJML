package com.gympass.usecases;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import com.gympass.model.Academia;
import com.gympass.model.CheckIn;
import com.gympass.repositories.AcademiasRepository;
import com.gympass.repositories.CheckInsRepository;
import com.gympass.usecases.exceptions.MaxDistanceException;
import com.gympass.usecases.exceptions.MaxNumberOfCheckInsException;
import com.gympass.usecases.exceptions.ResourceNotFoundException;
import com.gympass.utils.Coordenada;
import com.gympass.utils.CoordenadasUtil;

public class CheckInUseCase {
  private /*@ spec_public @*/ static final double DISTANCIA_MAXIMA_EM_QUILOMETROS = 0.1;
  private /*@ spec_public @*/ final CheckInsRepository checkInsRepository;
  private /*@ spec_public @*/ final AcademiasRepository academiasRepository;

  /*@ public normal_behavior
    @ requires checkInsRepository != null && academiasRepository != null;
    @ ensures this.checkInsRepository == checkInsRepository;
    @ ensures this.academiasRepository == academiasRepository;
    @*/
  //@ pure
  public CheckInUseCase(CheckInsRepository checkInsRepository, AcademiasRepository academiasRepository) {
    this.checkInsRepository = checkInsRepository;
    this.academiasRepository = academiasRepository;
  }

  /*@ public behavior
    @ requires usuarioId != null && academiaId != null;
    @ requires -90 <= usuarioLatitude && usuarioLatitude <= 90;
    @ requires -180 <= usuarioLongitude && usuarioLongitude <= 180;
    @ requires checkInsRepository.quantidade < Integer.MAX_VALUE;
    @ assignable checkInsRepository.conteudo, java.util.UUID.estadoAleatorio, LocalDateTime.estadoRelogio;
    @ ensures \result != null && \fresh(\result);
    @ ensures \result.getUsuarioId() == usuarioId && \result.getAcademiaId() == academiaId;
    @ ensures \result.validadoEm == null;
    @ ensures checkInsRepository.quantidade == \old(checkInsRepository.quantidade) + 1;
    @ signals_only ResourceNotFoundException, MaxDistanceException, MaxNumberOfCheckInsException;
    @ signals (Exception e) checkInsRepository.quantidade == \old(checkInsRepository.quantidade);
    @ signals (ResourceNotFoundException e) e.getMessage().equals("Recurso não encontrado.");
    @ signals (MaxDistanceException e) e.getMessage().equals("Distância máxima atingida.");
    @ signals (MaxNumberOfCheckInsException e) e.getMessage().equals("Número máximo de check-ins atingido.");
    @*/
  public CheckIn execute(String usuarioId, String academiaId, double usuarioLatitude, double usuarioLongitude)
      throws ResourceNotFoundException, MaxDistanceException, MaxNumberOfCheckInsException {

    Academia academia = buscarAcademia(academiaId);

    Coordenada coordenadaUsuario = new Coordenada(usuarioLatitude, usuarioLongitude);
    Coordenada coordenadaAcademia = new Coordenada(academia.getLatitude(), academia.getLongitude());
    double distancia = CoordenadasUtil.getDistanciaEntreCoordenadas(coordenadaUsuario, coordenadaAcademia);

    if (distancia > DISTANCIA_MAXIMA_EM_QUILOMETROS) {
      throw new MaxDistanceException();
    }
    //@ assert distancia <= DISTANCIA_MAXIMA_EM_QUILOMETROS;

    Optional<CheckIn> checkInNoMesmoDia = checkInsRepository.findByUserIdOnDate(usuarioId, LocalDate.now());

    if (checkInNoMesmoDia.isPresent()) {
      throw new MaxNumberOfCheckInsException();
    }
    //@ assert checkInNoMesmoDia.isEmpty();

    CheckIn checkIn = new CheckIn(usuarioId, academiaId);
    return checkInsRepository.create(checkIn);

  }

  /*@ public behavior
    @ requires usuarioId != null && academiaId != null && date != null;
    @ requires -90 <= usuarioLatitude && usuarioLatitude <= 90;
    @ requires -180 <= usuarioLongitude && usuarioLongitude <= 180;
    @ requires checkInsRepository.quantidade < Integer.MAX_VALUE;
    @ assignable checkInsRepository.conteudo, java.util.UUID.estadoAleatorio;
    @ ensures \result != null && \fresh(\result);
    @ ensures \result.getUsuarioId() == usuarioId && \result.getAcademiaId() == academiaId;
    @ ensures \result.validadoEm == null;
    @ ensures checkInsRepository.quantidade == \old(checkInsRepository.quantidade) + 1;
    @ signals_only ResourceNotFoundException, MaxDistanceException, MaxNumberOfCheckInsException;
    @ signals (Exception e) checkInsRepository.quantidade == \old(checkInsRepository.quantidade);
    @ signals (ResourceNotFoundException e) e.getMessage().equals("Recurso não encontrado.");
    @ signals (MaxDistanceException e) e.getMessage().equals("Distância máxima atingida.");
    @ signals (MaxNumberOfCheckInsException e) e.getMessage().equals("Número máximo de check-ins atingido.");
    @*/
  public CheckIn execute(String usuarioId, String academiaId, double usuarioLatitude, double usuarioLongitude,
      LocalDate date)
      throws ResourceNotFoundException, MaxDistanceException, MaxNumberOfCheckInsException {

    Academia academia = buscarAcademia(academiaId);

    Coordenada coordenadaUsuario = new Coordenada(usuarioLatitude, usuarioLongitude);
    Coordenada coordenadaAcademia = new Coordenada(academia.getLatitude(), academia.getLongitude());
    double distancia = CoordenadasUtil.getDistanciaEntreCoordenadas(coordenadaUsuario, coordenadaAcademia);

    if (distancia > DISTANCIA_MAXIMA_EM_QUILOMETROS) {
      throw new MaxDistanceException();
    }
    //@ assert distancia <= DISTANCIA_MAXIMA_EM_QUILOMETROS;

    Optional<CheckIn> checkInNoMesmoDia = checkInsRepository.findByUserIdOnDate(usuarioId, date);

    if (checkInNoMesmoDia.isPresent()) {
      throw new MaxNumberOfCheckInsException();
    }
    //@ assert checkInNoMesmoDia.isEmpty();

    LocalDateTime dataComHorario = date.atStartOfDay();
    //@ assert dataComHorario.toLocalDate().equals(date);
    CheckIn checkIn = new CheckIn(usuarioId, dataComHorario, academiaId);
    //@ assert checkIn.getCriadoEm() == dataComHorario;
    return checkInsRepository.create(checkIn);

  }

  /*@ private behavior
    @ requires academiaId != null;
    @ assignable \nothing;
    @ ensures \result != null && \result.getId().equals(academiaId);
    @ signals_only ResourceNotFoundException;
    @ signals (ResourceNotFoundException e)
    @     e.getMessage() != null && e.getMessage().equals("Recurso não encontrado.");
    @*/
  private Academia buscarAcademia(String academiaId) throws ResourceNotFoundException {
    Optional<Academia> academia = academiasRepository.findById(academiaId);

    if (academia.isEmpty()) {
      throw new ResourceNotFoundException();
    }

    return academia.get();
  }
}
