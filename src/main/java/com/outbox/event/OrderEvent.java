package com.outbox.event;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class OrderEvent {
    private String eventId;
    private Long orderId;
    private String productName;
    private Integer amount;
}
