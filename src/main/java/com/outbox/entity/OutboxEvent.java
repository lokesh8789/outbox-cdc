package com.outbox.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "outbox_event")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OutboxEvent {

    @Id
    private String id;

    private String topic;

    @Column(name = "event_key")
    private String eventKey;

    @Column(columnDefinition = "TEXT")
    private String payload;

}
