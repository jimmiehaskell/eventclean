-- V1__CREATE_TABLE_EVENTS_TB.sql
CREATE TABLE events_tb
(
    event_id             BIGINT NOT NULL,
    event_name           VARCHAR(255) NOT NULL ,
    event_description    TEXT,
    event_identification VARCHAR(255) NOT NULL UNIQUE,
    event_local          VARCHAR(255),
    event_capacity       VARCHAR(255),
    event_organizer      VARCHAR(255) NOT NULL,
    event_type           VARCHAR(50) NOT NULL,
    event_start          TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    event_end            TIMESTAMP WITHOUT TIME ZONE,
    event_created_at     TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    event_updated_at     TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_events_tb PRIMARY KEY (event_id)
);