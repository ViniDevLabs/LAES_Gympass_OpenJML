package com.gympass.usecases;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

import com.gympass.model.CheckIn;
import com.gympass.repositories.CheckInsRepository;
import com.gympass.usecases.exceptions.LateCheckInValidationException;
import com.gympass.usecases.exceptions.ResourceNotFoundException;

public class ValidarCheckInUseCase {
  private /*@ spec_public @*/ final CheckInsRepository checkInsRepository;

  /*@ public normal_behavior
    @ requires checkInsRepository != null;
    @ ensures this.checkInsRepository == checkInsRepository;
    @*/
  //@ pure
  public ValidarCheckInUseCase(CheckInsRepository checkInsRepository) {
    this.checkInsRepository = checkInsRepository;
  }

  /*@ public behavior
    @ requires checkInId != null;
    @ requires checkInsRepository.findById(checkInId).isPresent();
    @ ensures \result != null && \result.getId().equals(checkInId);
    @ ensures \result.validadoEm != null;
    @ ensures checkInsRepository.quantidade == \old(checkInsRepository.quantidade);
    @ signals_only LateCheckInValidationException;
    @ signals (LateCheckInValidationException e)
    @     e.getMessage().equals("O check-in apenas pode ser validado até 20 minutos depois de ser criado.");
    @ also
    @ public exceptional_behavior
    @ requires checkInId != null;
    @ requires !checkInsRepository.findById(checkInId).isPresent();
    @ assignable \nothing;
    @ signals_only ResourceNotFoundException;
    @ signals (ResourceNotFoundException e)
    @     e.getMessage() != null && e.getMessage().equals("Recurso não encontrado.");
    @*/
  public CheckIn execute(String checkInId)
      throws ResourceNotFoundException, LateCheckInValidationException {

    Optional<CheckIn> checkIn = checkInsRepository.findById(checkInId);

    if (checkIn.isEmpty()) {
      throw new ResourceNotFoundException();
    }

    long distanciaEmMinutosDaCriacaoDoCheckIn = Duration.between(checkIn.get().getCriadoEm(), LocalDateTime.now())
        .toMinutes();

    if (distanciaEmMinutosDaCriacaoDoCheckIn > 20) {
      throw new LateCheckInValidationException();
    }
    //@ assert distanciaEmMinutosDaCriacaoDoCheckIn <= 20;

    checkIn.get().setValidadoEm(LocalDateTime.now());
    CheckIn salvo = checkInsRepository.save(checkIn.get());
    //@ assert salvo == checkIn.get();
    return salvo;

  }

  /*@ public behavior
    @ requires checkInId != null && data != null;
    @ requires checkInsRepository.findById(checkInId).isPresent();
    @ ensures \result != null && \result.getId().equals(checkInId);
    @ ensures \result.validadoEm == data;
    @ ensures checkInsRepository.quantidade == \old(checkInsRepository.quantidade);
    @ signals_only LateCheckInValidationException;
    @ signals (LateCheckInValidationException e)
    @     e.getMessage().equals("O check-in apenas pode ser validado até 20 minutos depois de ser criado.");
    @ also
    @ public exceptional_behavior
    @ requires checkInId != null && data != null;
    @ requires !checkInsRepository.findById(checkInId).isPresent();
    @ assignable \nothing;
    @ signals_only ResourceNotFoundException;
    @ signals (ResourceNotFoundException e)
    @     e.getMessage() != null && e.getMessage().equals("Recurso não encontrado.");
    @*/
  public CheckIn execute(String checkInId, LocalDateTime data)
      throws ResourceNotFoundException, LateCheckInValidationException {

    Optional<CheckIn> checkIn = checkInsRepository.findById(checkInId);

    if (checkIn.isEmpty()) {
      throw new ResourceNotFoundException();
    }

    long distanciaEmMinutosDaCriacaoDoCheckIn = Duration.between(checkIn.get().getCriadoEm(), data)
        .toMinutes();

    if (distanciaEmMinutosDaCriacaoDoCheckIn > 20) {
      throw new LateCheckInValidationException();
    }
    //@ assert distanciaEmMinutosDaCriacaoDoCheckIn <= 20;

    checkIn.get().setValidadoEm(data);
    CheckIn salvo = checkInsRepository.save(checkIn.get());
    //@ assert salvo == checkIn.get();
    return salvo;

  }
}
