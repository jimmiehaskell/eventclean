package dev.jimmiehaskell.eventclean.core.entities;

import dev.jimmiehaskell.eventclean.core.enums.EventType;

import java.time.Instant;

/*
 * nome
 * descrição
 * inicio
 * indentificador
 * local
 * capacidade
 * tipo / networking, musica, palestra
 *
 */
public record Event(
        Long eventId,
        String eventName,
        String eventDescription,
        String eventIdentification,
        String eventLocal,
        String eventCapacity,
        String eventOrganizer,
        EventType eventType,
        Instant eventStart,
        Instant eventEnd,
        Instant eventCreatedAt,
        Instant eventUpdatedAt
) { }