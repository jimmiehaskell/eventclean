package dev.jimmiehaskell.eventclean.infrastructure.persistence.repositories;

import dev.jimmiehaskell.eventclean.infrastructure.persistence.EventEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<EventEntity, Long> { }
