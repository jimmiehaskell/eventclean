package dev.jimmiehaskell.eventclean.infrastructure.controllers;

import dev.jimmiehaskell.eventclean.infrastructure.persistence.EventEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/events")
public interface EventController {

    @PostMapping("")
    String createEvent(@RequestBody EventEntity event);

}
