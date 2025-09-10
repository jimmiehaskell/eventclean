package dev.jimmiehaskell.eventclean.core.usecases;

import dev.jimmiehaskell.eventclean.core.entities.Event;

public interface CaseCreateEvent {

    public Event execute(Event event);
}
