package dev.jimmiehaskell.eventclean.infrastructure.persistence;

import dev.jimmiehaskell.eventclean.core.enums.EventType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "events_tb")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EventEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eventId;

    private String eventName;

    private String eventDescription;

    private String eventIdentification;

    private String eventLocal;

    private String eventCapacity;

    private String eventOrganizer;

    @Enumerated(EnumType.STRING) // Estudar sobre como implementar essa validação pelo banco de dados
    private EventType eventType;

    private Instant eventStart;

    private Instant eventEnd;

    private Instant eventCreatedAt;

    private Instant eventUpdatedAt;
}
