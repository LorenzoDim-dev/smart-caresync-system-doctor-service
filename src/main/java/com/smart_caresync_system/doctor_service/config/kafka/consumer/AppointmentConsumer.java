package com.smart_caresync_system.doctor_service.config.kafka.consumer;

import com.smart_caresync_system.doctor_service.config.kafka.event.AppointmentApprovedEvent;
import com.smart_caresync_system.doctor_service.config.kafka.event.AppointmentRejectedEvent;
import com.smart_caresync_system.doctor_service.config.kafka.event.AppointmentScheduledEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AppointmentConsumer {

    @KafkaListener(
            topics = "appointment-scheduled",
            groupId = "doctor-group",
            containerFactory = "appointmentScheduledEventContainerFactory"
    )
    public void consumeScheduledEvent(AppointmentScheduledEvent event, @Header("correlation-id") String correlationId, @Header("event-type") String eventType,
                                      @Header("event-version") String eventVersion) {
        log.info("Doctor Service received appointment scheduled event: {}", event);
        log.info("Correlation ID: {}", correlationId);
        log.info("Event Type: {}", eventType);
        log.info("Event Version: {}", eventVersion);

    }

    @KafkaListener(
            topics = "appointment-approved",
            groupId = "doctor-group",
            containerFactory = "appointmentApprovedEventContainerFactory"
    )
    public void consumeApprovedEvent(AppointmentApprovedEvent event) {
        log.info("Doctor Service approved appointment: {}", event);

    }

    @KafkaListener(
            topics = "appointment-rejected",
            groupId = "doctor-group",
            containerFactory = "appointmentRejectedEventContainerFactory"
    )
    public void consumeRejectedEvent(AppointmentRejectedEvent event) {
        log.info("Doctor Service rejected appointment: {}", event);

    }
}


